package es.ies.claudiomoyano.dam2.pmdm.holamundo;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Log.d(this.getLocalClassName(), "Estoy onCreate");

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    @Override
    protected void onStart(){
        super.onStart();
        Log.d(this.getLocalClassName(), "Estoy onStart");
    }

    @Override
    protected void onResume(){
        super.onResume();
        Log.d(this.getLocalClassName(), "Estoy onResume");
    }

    @Override
    protected void onPause(){
        super.onPause();
        Log.d(this.getLocalClassName(), "Estoy onPause");
    }

    @Override
    protected void onStop(){
        super.onStop();
        Log.d(this.getLocalClassName(), "Estoy onStop");
    }

    @Override
    protected void onRestart(){
        super.onRestart();
        Log.d(this.getLocalClassName(), "Estoy onRetart");
    }

    @Override
    protected void onDestroy(){
        super.onDestroy();
        Log.d(this.getLocalClassName(), "Estoy onDestroy");
        //Intent ejemplo = new Intent(this, MainActivity2.class);
        //startActivity(ejemplo);

        Intent ejemplo= new Intent(Intent.ACTION_VIEW);
        ejemplo.setData(Uri.parse("https://www.google.es"));
        startActivity(ejemplo);
    }
}