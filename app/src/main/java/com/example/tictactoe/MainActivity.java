package com.example.tictactoe;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.example.tictactoe.model.TicTacToeModel;

public class MainActivity extends AppCompatActivity {

    private TicTacToeModel model;
    private TextView statusText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toast.makeText(this, "MainActivity started!", Toast.LENGTH_SHORT).show();

        // Initialize model and statusText safely
        model = new TicTacToeModel();
        statusText = findViewById(R.id.statusText);

        if (statusText == null) {
            Toast.makeText(this, "statusText not found in layout!", Toast.LENGTH_LONG).show();
        }

        // Ensure gridLayout exists
        GridLayout gridLayout = findViewById(R.id.gridLayout);
        if (gridLayout == null) {
            Toast.makeText(this, "gridLayout not found in layout!", Toast.LENGTH_LONG).show();
        }
    }

    public void onCellClicked(View view) {
        try {
            Button clickedButton = (Button) view;

            // Check if model is null
            if (model == null) {
                Toast.makeText(this, "Model is NULL!", Toast.LENGTH_LONG).show();
                return;
            }

            // Validate tag presence
            Object tagObj = clickedButton.getTag();
            if (tagObj == null) {
                Toast.makeText(this, "Tag missing on button!", Toast.LENGTH_LONG).show();
                return;
            }

            String tag = tagObj.toString();
            String[] parts = tag.split(",");
            if (parts.length != 2) {
                Toast.makeText(this, "Invalid tag format: " + tag, Toast.LENGTH_LONG).show();
                return;
            }

            int row = Integer.parseInt(parts[0]);
            int col = Integer.parseInt(parts[1]);

            if (model.makeMove(row, col)) {
                clickedButton.setText(String.valueOf(model.getCurrentPlayer()));

                if (model.checkWinner()) {
                    statusText.setText("Player " + model.getCurrentPlayer() + " wins!");
                    disableBoard();
                } else if (model.isBoardFull()) {
                    statusText.setText("It's a Draw!");
                } else {
                    model.switchPlayer();
                    statusText.setText("Player " + model.getCurrentPlayer() + "'s turn");
                }
            }
        } catch (Exception e) {
            Toast.makeText(this, "Crash: " + e.getClass().getSimpleName() + " - " + e.getMessage(), Toast.LENGTH_LONG).show();
            e.printStackTrace();
        }
    }

    public void onResetClicked(View view) {
        model.resetBoard();
        GridLayout gridLayout = findViewById(R.id.gridLayout);
        for (int i = 0; i < gridLayout.getChildCount(); i++) {
            Button button = (Button) gridLayout.getChildAt(i);
            button.setText("");
            button.setEnabled(true);
        }
        statusText.setText("Player X's turn");
    }

    private void disableBoard() {
        GridLayout gridLayout = findViewById(R.id.gridLayout);
        for (int i = 0; i < gridLayout.getChildCount(); i++) {
            gridLayout.getChildAt(i).setEnabled(false);
        }
    }
}
