package aahl.appmispeliculas;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

import aahl.appmispeliculas.models.Pelicula;

public class MainActivity extends AppCompatActivity {

    private List<Pelicula> listaDePeliculas = new ArrayList<>();
    private PeliculaAdapter adapter;
    private ActivityResultLauncher<Intent> addEditMovieLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        RecyclerView recyclerView = findViewById(R.id.recyclerViewPeliculas);
        FloatingActionButton fabAgregar = findViewById(R.id.fabAgregar);

        configurarRecyclerView(recyclerView);
        cargarDatosDeEjemplo();

        // Este es el nuevo y recomendado método para recibir resultados de otra Activity
        addEditMovieLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                        Intent data = result.getData();

                        if (data.getBooleanExtra("borrar", false)) {
                            int positionToDelete = data.getIntExtra("position", -1);
                            if (positionToDelete != -1) {
                                listaDePeliculas.remove(positionToDelete);
                                adapter.notifyDataSetChanged();
                                Toast.makeText(this, "Película borrada", Toast.LENGTH_SHORT).show();
                            }
                            return; // Salir del método si se borró una película
                        }

                        Pelicula pelicula = data.getSerializableExtra("pelicula", Pelicula.class);
                        int position = data.getIntExtra("position", -1);

                        if (position == -1) { // Es una película nueva
                            listaDePeliculas.add(pelicula);
                            Toast.makeText(this, "Película guardada", Toast.LENGTH_SHORT).show();
                        } else { // Es una película existente que se actualizó
                            listaDePeliculas.set(position, pelicula);
                            Toast.makeText(this, "Película actualizada", Toast.LENGTH_SHORT).show();
                        }
                        adapter.notifyDataSetChanged(); // Refresca la lista visualmente
                    }
                });

        fabAgregar.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddEditMovieActivity.class);
            addEditMovieLauncher.launch(intent);
        });
    }

    private void configurarRecyclerView(RecyclerView recyclerView) {
        adapter = new PeliculaAdapter(listaDePeliculas);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        // Agregar el separador
        androidx.recyclerview.widget.DividerItemDecoration dividerItemDecoration =
                new androidx.recyclerview.widget.DividerItemDecoration(
                        recyclerView.getContext(),
                        LinearLayoutManager.VERTICAL
                );
        recyclerView.addItemDecoration(dividerItemDecoration);

        adapter.setOnItemClickListener(position -> {
            Intent intent = new Intent(MainActivity.this, AddEditMovieActivity.class);
            intent.putExtra("pelicula", listaDePeliculas.get(position));
            intent.putExtra("position", position);
            addEditMovieLauncher.launch(intent);
        });
    }

    private void cargarDatosDeEjemplo() {
        // Simulamos que cargamos estos datos desde un archivo o internet
        String jsonPeliculas = "[{\"nombre\":\"Duna: Parte Dos\",\"vista\":false},{\"nombre\":\"Oppenheimer\",\"vista\":true},{\"nombre\":\"Interestelar\",\"vista\":false}]";

        Gson gson = new Gson();
        Type tipoListaPeliculas = new TypeToken<ArrayList<Pelicula>>(){}.getType();
        List<Pelicula> peliculasIniciales = gson.fromJson(jsonPeliculas, tipoListaPeliculas);

        listaDePeliculas.addAll(peliculasIniciales);
        adapter.notifyDataSetChanged(); // Avisa a la lista que ya tiene datos para mostrar
    }

}