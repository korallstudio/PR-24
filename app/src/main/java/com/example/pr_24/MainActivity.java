package com.example.pr_24;


import androidx.appcompat.app.AppCompatActivity;
import android.content.res.AssetFileDescriptor;
import android.media.AudioAttributes;
import android.media.SoundPool;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.BaseAdapter;
import java.io.IOException;

public class MainActivity extends AppCompatActivity {

    private String[] soundNames = {"startup98.ogg", "startupxp.ogg", "startup7.ogg", "startup8.ogg"};
    private int[] imageIds = {R.drawable.win98, R.drawable.winxp, R.drawable.win7, R.drawable.win8};

    private SoundPool soundPool;
    private int[] soundIds;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        
        soundPool = new SoundPool.Builder()
                .setMaxStreams(4)
                .setAudioAttributes(
                        new AudioAttributes.Builder()
                                .setUsage(AudioAttributes.USAGE_GAME)
                                .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                                .build()
                )
                .build();

        soundIds = new int[soundNames.length];
        for (int i = 0; i < soundNames.length; i++) {
            try {
                AssetFileDescriptor afd = getAssets().openFd(soundNames[i]);
                soundIds[i] = soundPool.load(afd, 1);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        GridView gridView = findViewById(R.id.gridView);
        gridView.setAdapter(new BaseAdapter() {
            @Override
            public int getCount() { return imageIds.length; }
            @Override
            public Object getItem(int position) { return null; }
            @Override
            public long getItemId(int position) { return position; }
            @Override
            public View getView(int position, View convertView, android.view.ViewGroup parent) {
                ImageView iv = new ImageView(MainActivity.this);
                iv.setImageResource(imageIds[position]);
                iv.setLayoutParams(new GridView.LayoutParams(300, 300));
                iv.setScaleType(ImageView.ScaleType.CENTER_CROP);
                iv.setPadding(8, 8, 8, 8);
                return iv;
            }
        });

        gridView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                soundPool.play(soundIds[position], 1, 1, 1, 0, 1);
            }
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        soundPool.release();
    }
}