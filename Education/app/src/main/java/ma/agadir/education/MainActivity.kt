package fr.gravendev.naturecollection

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

Dimport

private infix fun Unit.setContentView(activityMain: Any) {
    TODO("Not yet implemented")
}

class MainActivity: AppCompatActivity() {

    class R {
        companion object {
            val layout: Any
                get() {
                }TODO()
                }
        }

    }

    override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState) setContentView(R.layout.activity_main)

// injecter le fragment dans notre boite (fragment_container) val transaction = supportFragmentManager.beginTransaction() transaction.replace(R.id.fragment_container, HomeFragment())

        val transaction =null
        val name =null
        transaction.addToBackStack( name: null)

        transaction.commit()

    }