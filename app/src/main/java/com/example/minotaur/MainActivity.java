package com.example.minotaur;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.Menu;
import android.widget.Toast;

import com.google.android.material.navigation.NavigationView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;

import com.example.minotaur.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private AppBarConfiguration mAppBarConfiguration;
    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.appBarMain.toolbar);

        binding.appBarMain.fab.setOnClickListener(view -> {
            String[] possibleChatGptPackages = {
                    "com.openai.chatgpt",
                    "com.openai.chatgpt.beta",
                    "com.openai.chatgpt.lite",
                    "io.openai.chat",
                    "com.chatgpt.ai.chat.bot"
            };

            Intent launchIntent = null;
            for (String pkg : possibleChatGptPackages) {
                launchIntent = getPackageManager().getLaunchIntentForPackage(pkg);
                if (launchIntent != null) break;
            }

            if (launchIntent != null) {
                startActivity(launchIntent);
            } else {
             
                Toast.makeText(this, "ChatGPT app not found. Redirecting to Play Store...", Toast.LENGTH_SHORT).show();
                Intent playStoreIntent = new Intent(Intent.ACTION_VIEW,
                        Uri.parse("https://play.google.com/store/apps/details?id=com.openai.chatgpt"));
                startActivity(playStoreIntent);
            }
        });

        DrawerLayout drawer = binding.drawerLayout;
        NavigationView navigationView = binding.navView;

        mAppBarConfiguration = new AppBarConfiguration.Builder(
                R.id.nav_home,
                R.id.nav_signup,
                R.id.nav_login,
                R.id.nav_profile,
                R.id.nav_stockList
        )
                .setOpenableLayout(drawer)
                .build();

        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_main);
        NavigationUI.setupActionBarWithNavController(this, navController, mAppBarConfiguration);
        NavigationUI.setupWithNavController(navigationView, navController);

        if (getIntent() != null && "profile".equals(getIntent().getStringExtra("openFragment"))) {
            navController.navigate(R.id.nav_profile);
        }

        navigationView.setNavigationItemSelectedListener(item -> {
            int id = item.getItemId();

            if (id == R.id.nav_calculater) {
                Intent intent = new Intent(MainActivity.this, CalculatorActivity.class);
                startActivity(intent);
                drawer.closeDrawers();
                return true;
            } else if (id == R.id.nav_stockchart) {
                Intent intent = new Intent(MainActivity.this, StockActivity.class);
                startActivity(intent);
                drawer.closeDrawers();
                return true;
            } else {
                boolean handled = NavigationUI.onNavDestinationSelected(item, navController);
                drawer.closeDrawers();
                return handled || super.onOptionsItemSelected(item);
            }
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main, menu);
        return true;
    }

    @Override
    public boolean onSupportNavigateUp() {
        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_main);
        return NavigationUI.navigateUp(navController, mAppBarConfiguration)
                || super.onSupportNavigateUp();
    }
}
