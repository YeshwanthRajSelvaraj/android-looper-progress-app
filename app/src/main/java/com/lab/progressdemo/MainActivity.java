package com.lab.progressdemo;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;


public class MainActivity extends AppCompatActivity {
    private static final int PROGRESS_INTERVAL_MS = 60;
    private MaterialButton btnPause;
    private MaterialButton btnReset;
    private MaterialButton btnResume;
    private MaterialButton btnStart;
    private ProgressBar progressBarCircular;
    private ProgressBar progressBarHorizontal;
    private Runnable progressRunnable;
    private TextView tvPercent;
    private TextView tvStatus;
    private TextView tvStepInfo;
    private int progress = 0;
    private State currentState = State.IDLE;
    private final Handler progressHandler = new Handler(Looper.getMainLooper());

    private enum State {
        IDLE,
        RUNNING,
        PAUSED,
        COMPLETED
    }

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        initializeViews();
        setupRunnable();
        setupButtonListeners();
        updateUIState();
    }

    private void initializeViews() {
        this.tvPercent = (TextView) findViewById(R.id.tvPercent);
        this.tvStatus = (TextView) findViewById(R.id.tvStatus);
        this.tvStepInfo = (TextView) findViewById(R.id.tvStepInfo);
        this.progressBarHorizontal = (ProgressBar) findViewById(R.id.progressBarHorizontal);
        this.progressBarCircular = (ProgressBar) findViewById(R.id.progressBarCircular);
        this.btnStart = findViewById(R.id.btnStart);
        this.btnPause = findViewById(R.id.btnPause);
        this.btnResume = findViewById(R.id.btnResume);
        this.btnReset = findViewById(R.id.btnReset);
    }

    private void setupRunnable() {
        this.progressRunnable = new Runnable() {
            @Override // java.lang.Runnable
            public void run() {
                if (MainActivity.this.currentState == State.RUNNING) {
                    int i = MainActivity.this.progress;
                    MainActivity mainActivity = MainActivity.this;
                    if (i < 100) {
                        mainActivity.progress++;
                        MainActivity.this.updateProgressDisplay();
                        MainActivity.this.progressHandler.postDelayed(this, 60L);
                    } else {
                        mainActivity.currentState = State.COMPLETED;
                        MainActivity.this.updateProgressDisplay();
                        MainActivity.this.updateUIState();
                        Toast.makeText((Context) MainActivity.this, (CharSequence) "Experiment 3: Task reached 100%!", 0).show();
                    }
                }
            }
        };
    }

    private void setupButtonListeners() {
        this.btnStart.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                MainActivity.this.handle_setupButtonListeners_0(view);
            }
        });
        this.btnPause.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                MainActivity.this.handle_setupButtonListeners_1(view);
            }
        });
        this.btnResume.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                MainActivity.this.handle_setupButtonListeners_2(view);
            }
        });
        this.btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                MainActivity.this.handle_setupButtonListeners_3(view);
            }
        });
    }

    
    public  void handle_setupButtonListeners_0(View v) {
        if (this.currentState == State.RUNNING) {
            return;
        }
        this.progress = 0;
        this.currentState = State.RUNNING;
        updateProgressDisplay();
        updateUIState();
        this.progressHandler.removeCallbacks(this.progressRunnable);
        this.progressHandler.postDelayed(this.progressRunnable, 60L);
    }

    
    public  void handle_setupButtonListeners_1(View v) {
        if (this.currentState == State.RUNNING) {
            this.currentState = State.PAUSED;
            this.progressHandler.removeCallbacks(this.progressRunnable);
            updateUIState();
        }
    }

    
    public  void handle_setupButtonListeners_2(View v) {
        if (this.currentState == State.PAUSED) {
            this.currentState = State.RUNNING;
            updateUIState();
            this.progressHandler.postDelayed(this.progressRunnable, 60L);
        }
    }

    
    public  void handle_setupButtonListeners_3(View v) {
        this.progressHandler.removeCallbacks(this.progressRunnable);
        this.progress = 0;
        this.currentState = State.IDLE;
        updateProgressDisplay();
        updateUIState();
    }

    
    public void updateProgressDisplay() {
        this.tvPercent.setText(this.progress + "%");
        this.progressBarHorizontal.setProgress(this.progress);
        this.tvStepInfo.setText("Step: " + this.progress + " / 100");
        if (this.progress == 100) {
            this.tvStatus.setText(R.string.status_completed);
            this.progressBarCircular.setVisibility(8);
            return;
        }
        if (this.currentState == State.RUNNING) {
            this.tvStatus.setText("Processing data: " + this.progress + "%");
            this.progressBarCircular.setVisibility(0);
            return;
        }
        State state = this.currentState;
        State state2 = State.PAUSED;
        TextView textView = this.tvStatus;
        if (state == state2) {
            textView.setText("Paused at " + this.progress + "%");
        } else {
            textView.setText(R.string.status_idle);
            this.progressBarCircular.setVisibility(8);
        }
    }

    
    public void updateUIState() {
        switch (this.currentState) {
            case IDLE:
                this.btnStart.setEnabled(true);
                this.btnPause.setEnabled(false);
                this.btnResume.setEnabled(false);
                this.btnReset.setEnabled(false);
                this.tvStatus.setText(R.string.status_idle);
                this.progressBarCircular.setVisibility(8);
                break;
            case RUNNING:
                this.btnStart.setEnabled(false);
                this.btnPause.setEnabled(true);
                this.btnResume.setEnabled(false);
                this.btnReset.setEnabled(true);
                this.tvStatus.setText(R.string.status_running);
                this.progressBarCircular.setVisibility(0);
                break;
            case PAUSED:
                this.btnStart.setEnabled(false);
                this.btnPause.setEnabled(false);
                this.btnResume.setEnabled(true);
                this.btnReset.setEnabled(true);
                this.tvStatus.setText("Task paused at " + this.progress + "%");
                this.progressBarCircular.setVisibility(8);
                break;
            case COMPLETED:
                this.btnStart.setEnabled(true);
                this.btnPause.setEnabled(false);
                this.btnResume.setEnabled(false);
                this.btnReset.setEnabled(true);
                this.tvStatus.setText(R.string.status_completed);
                this.progressBarCircular.setVisibility(8);
                break;
        }
    }

    protected void onDestroy() {
        super.onDestroy();
        this.progressHandler.removeCallbacks(this.progressRunnable);
    }
}
