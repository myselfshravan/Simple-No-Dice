package com.example.simplenodice;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private ImageView imageViewDice;
    private final DiceRoller diceRoller = new DiceRoller();

    public void simplenodice(View view) {
        Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://linktr.ee/shravan_revanna"));
        startActivity(browserIntent);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        imageViewDice = findViewById(R.id.image_view_dice);
        imageViewDice.setContentDescription(getString(R.string.click_on_dice_to_roll));
        imageViewDice.setOnClickListener(v -> rollDice());
    }

    private void rollDice() {
        int value = diceRoller.roll();
        imageViewDice.setImageResource(DiceRoller.drawableFor(value));
        // Screen readers announce the result.
        imageViewDice.setContentDescription(getString(R.string.dice_shows, value));
    }
}
