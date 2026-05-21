package mx.edu.tesoem.isc.tsdmh.tsdmh_7s11_p2p1_ghgj;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class REcibe2Activity extends AppCompatActivity {
    TextView lblinfo;
    String nombre, edad, correo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_recibe2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        lblinfo = findViewById(R.id.lblinfo);
        Bundle datos = getIntent().getExtras();
        nombre = datos.getString("nombre");
        edad = datos.getString("edad");
        correo = datos.getString("correo");
        lblinfo.setText(
                "INFORMACIÓN RECIBIDA\n\n" +
                        "Nombre: " + nombre +
                        "\nEdad: " + edad +
                        "\nCorreo: " + correo
        );
    }
    public void OnClickregresa(View v){
        Intent intent = new Intent();
        intent.putExtra("nombre", nombre);
        intent.putExtra("edad", edad);
        intent.putExtra("correo", correo);
        setResult(RESULT_OK,intent);
        finish();

    }
    public void  OnClickCancela(View v){
    setResult(RESULT_CANCELED);
    finish();
    }
}