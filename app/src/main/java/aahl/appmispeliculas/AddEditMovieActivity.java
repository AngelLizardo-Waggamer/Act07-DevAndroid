package aahl.appmispeliculas;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Space;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import aahl.appmispeliculas.models.Pelicula;

public class AddEditMovieActivity extends AppCompatActivity {

    private EditText editTextNombrePelicula;
    private CheckBox checkBoxVista;
    private Button buttonGuardar;
    private Button buttonBorrar;
    private Space spacerBotonesDeAccion;
    private TextView TextViewTitulo;

    private int posicionPelicula = -1; // -1 significa que es una película nueva

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit_movie);

        TextViewTitulo = findViewById(R.id.TituloAgregarOEditar);
        editTextNombrePelicula = findViewById(R.id.editTextNombrePelicula);
        checkBoxVista = findViewById(R.id.checkBoxVista);
        buttonGuardar = findViewById(R.id.buttonGuardar);
        buttonBorrar = findViewById(R.id.buttonBorrar);
        spacerBotonesDeAccion = findViewById(R.id.spacerBotonesDeAccion);

        // Revisa si la pantalla anterior envió datos para editar
        if (getIntent().hasExtra("pelicula")) {
            Pelicula pelicula = getIntent().getSerializableExtra("pelicula", Pelicula.class);
            posicionPelicula = getIntent().getIntExtra("position", -1);

            TextViewTitulo.setText("Editar Película");
            editTextNombrePelicula.setText(pelicula.getNombre());
            checkBoxVista.setChecked(pelicula.peliculaYaFueVista());
            buttonGuardar.setText("Actualizar");
            spacerBotonesDeAccion.setVisibility(View.VISIBLE);
            buttonBorrar.setVisibility(View.VISIBLE);
            setTitle("Editar Película");
        } else {
            TextViewTitulo.setText("Agregar Película");
            setTitle("Agregar Película");
        }

        buttonGuardar.setOnClickListener(v -> guardarPelicula());
        buttonBorrar.setOnClickListener(v -> borrarPelicula());
    }

    private void guardarPelicula() {
        String nombre = editTextNombrePelicula.getText().toString().trim();
        boolean vista = checkBoxVista.isChecked();

        if (nombre.isEmpty()) {
            editTextNombrePelicula.setError("El nombre no puede estar vacío");
            return;
        }

        Pelicula peliculaGuardada = new Pelicula(nombre, vista);
        Intent intentDeResultado = new Intent();
        intentDeResultado.putExtra("pelicula", peliculaGuardada);
        intentDeResultado.putExtra("position", posicionPelicula);

        setResult(Activity.RESULT_OK, intentDeResultado);
        finish(); // Cierra esta pantalla y regresa a la principal
    }

    private void borrarPelicula() {
        Intent intentDeResultado = new Intent();
        intentDeResultado.putExtra("position", posicionPelicula);
        intentDeResultado.putExtra("borrar", true);

        setResult(Activity.RESULT_OK, intentDeResultado);
        finish(); // Cierra esta pantalla y regresa a la principal
    }

}