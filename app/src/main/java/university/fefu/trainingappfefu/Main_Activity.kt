package university.fefu.trainingappfefu

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import university.fefu.trainingappfefu.databinding.ActivityMainBinding

class Main_Activity : AppCompatActivity() {
    internal lateinit var binding: ActivityMainBinding


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .setReorderingAllowed(true)
                .add(R.id.fragment_container, ActivityFragment(), "ACTIVITY_TAG")
                .commit()
        }

        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_activity -> {
                    switchFragment(ActivityFragment(), "ACTIVITY_TAG")
                    binding.fabNewActivity.show()
                    true
                }
                R.id.nav_profile -> {
                    switchFragment(Edit_Profile_Fragment(), "PROFILE_TAG")
                    binding.fabNewActivity.hide()
                    true
                }
                else -> false
            }
        }

        binding.fabNewActivity.setOnClickListener {
            supportFragmentManager.beginTransaction()
                .setReorderingAllowed(true)
                .replace(R.id.fragment_container, Make_New_Activity_Fragment(), "NEW_ACTIVITY_TAG")
                .addToBackStack(null)
                .commit()
            binding.fabNewActivity.hide()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
    }

    private fun switchFragment(fragment: Fragment, tag: String) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment, tag)
            .commit()
    }
}