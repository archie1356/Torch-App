package com.example.torchnew;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraManager;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    ImageView btn;
    CameraManager cameraManager;
    String cameraid;
    boolean isClicked=false;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        btn=findViewById(R.id.imageView);
        cameraManager=(CameraManager) getSystemService(Context.CAMERA_SERVICE);
        try {
            cameraid=cameraManager.getCameraIdList()[0];
        }catch (Exception e){
            e.printStackTrace();
        }
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(isClicked==false){
                    try {
                        cameraManager.setTorchMode(cameraid,true);
                        isClicked=true;
                        btn.setImageResource(R.drawable.power_on);
                    } catch (CameraAccessException e) {
                        throw new RuntimeException(e);
                    }
                }else{
                    try {
                        cameraManager.setTorchMode(cameraid,false);
                        isClicked=false;
                        btn.setImageResource(R.drawable.power_off);
                    } catch (CameraAccessException e) {
                        throw new RuntimeException(e);
                    }
                }

            }
        });
        btn.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {

                for (int i=0;i<100;i++){
                    try {
                        cameraManager.setTorchMode(cameraid,true);
                    } catch (CameraAccessException e) {
                        throw new RuntimeException(e);
                    }
                    for (int j=0;j<100;j++){
                        try {
                            cameraManager.setTorchMode(cameraid,false);
                        } catch (CameraAccessException e) {
                            throw new RuntimeException(e);
                        }


                    }

                }
                return true;
            }
        });
    }
}