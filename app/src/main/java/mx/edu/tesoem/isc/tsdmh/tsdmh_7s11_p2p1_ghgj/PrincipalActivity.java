package mx.edu.tesoem.isc.tsdmh.tsdmh_7s11_p2p1_ghgj;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class PrincipalActivity extends AppCompatActivity implements View.OnClickListener {
ActivityResultLauncher<Intent> Lanzador= registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback<ActivityResult>() {
    @Override
    public void onActivityResult(ActivityResult r) {
        if (r.getResultCode() == RESULT_OK) {
            Intent intent = r.getData();

            String nombre = intent.getStringExtra("nombre");
            String edad = intent.getStringExtra("edad");
            String correo = intent.getStringExtra("correo");

            AlertDialog.Builder builder =
                    new AlertDialog.Builder(PrincipalActivity.this);

            builder.setTitle("DATOS RECIBIDOS");

            builder.setMessage(
                    "Nombre: " + nombre +
                            "\n\nEdad: " + edad +
                            "\n\nCorreo:\n" + correo
            );

            builder.setPositiveButton("OK", null);

            builder.show();
        }
        if (r.getResultCode() == RESULT_CANCELED) {
            Toast.makeText(PrincipalActivity.this, "El usuario cancelo..", Toast.LENGTH_SHORT).show();
        }
    }

});

    EditText txtnombre, txtedad, txtcorreo;
Button btnenvia;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_principal);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        txtnombre = findViewById(R.id.txtnombre);
        txtedad = findViewById(R.id.txtedad);
        txtcorreo = findViewById(R.id.txtcorreo);
        btnenvia=findViewById(R.id.p1btn1);
        btnenvia.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
       Intent intent = new Intent(this, REcibe2Activity.class);
        intent.putExtra("nombre", txtnombre.getText().toString());
        intent.putExtra("edad", txtedad.getText().toString());
        intent.putExtra("correo", txtcorreo.getText().toString());
       Lanzador.launch(intent);
    }
}