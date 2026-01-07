package com.example.cezar;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import com.example.cezar.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    ActivityMainBinding binding;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);
        binding.button.setOnClickListener(view1 -> Show(encode(binding.textToEncode.getText().toString(),Integer.parseInt(binding.key.getText().toString()))));
    }

    private void Show(String encode)
    {
        binding.output.setText(encode);
    }

    String encode(String textToEncode, int offset)
    {
        String textEncoded = "";
        int charId = 0;
        for (int i = 0; i < textToEncode.length(); i++) {
            if (textToEncode.charAt(i)==' ')
            {
                textEncoded += textToEncode.charAt(i);
                continue;
            }
            charId = ((int)textToEncode.charAt(i))-96;
            offset = offset%25;
            if (charId+offset<=0)
            {
                textEncoded += (char)(122+offset+charId);
            }
            else if (charId+offset>=25)
            {
                textEncoded += (char) (95+ charId + offset-25);
            }
            else
            {
                textEncoded += (char) ((int) textToEncode.charAt(i) + offset);
            }
        }
        return textEncoded;
    }
}