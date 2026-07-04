package com.example.tugas13uidesign

import android.os.Build
import android.os.Bundle
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.edit
import androidx.core.widget.NestedScrollView
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.button.MaterialButton
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.android.material.snackbar.Snackbar
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

class MainActivity : AppCompatActivity() {

    private val preferences by lazy {
        getSharedPreferences("student_identity", MODE_PRIVATE)
    }

    private lateinit var root: View
    private lateinit var scrollView: NestedScrollView
    private lateinit var bottomNavigation: BottomNavigationView

    private lateinit var sectionHome: LinearLayout
    private lateinit var sectionComponents: LinearLayout
    private lateinit var sectionLanguage: LinearLayout

    private lateinit var nameInputLayout: TextInputLayout
    private lateinit var nimInputLayout: TextInputLayout
    private lateinit var nameInput: TextInputEditText
    private lateinit var nimInput: TextInputEditText

    private lateinit var previewText: TextView
    private lateinit var currentLanguageText: TextView

    private var activePageId: Int = R.id.nav_home

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        bindViews()
        loadSavedIdentity()
        updateCurrentLanguageText()
        configureActions()
        showPage(R.id.nav_home)
    }

    private fun bindViews() {
        root = findViewById(R.id.rootCoordinator)
        scrollView = findViewById(R.id.contentScroll)
        bottomNavigation = findViewById(R.id.bottomNavigation)

        sectionHome = findViewById(R.id.sectionHome)
        sectionComponents = findViewById(R.id.sectionComponents)
        sectionLanguage = findViewById(R.id.sectionLanguage)

        nameInputLayout = findViewById(R.id.nameInputLayout)
        nimInputLayout = findViewById(R.id.nimInputLayout)
        nameInput = findViewById(R.id.inputStudentName)
        nimInput = findViewById(R.id.inputStudentNim)

        previewText = findViewById(R.id.textPreview)
        currentLanguageText = findViewById(R.id.textCurrentLanguage)
    }

    private fun configureActions() {
        bottomNavigation.setOnItemSelectedListener { item ->
            showPage(item.itemId)
            true
        }

        findViewById<MaterialButton>(R.id.buttonSave).setOnClickListener {
            saveIdentity()
        }

        findViewById<MaterialButton>(R.id.buttonClear).setOnClickListener {
            clearIdentity()
        }

        findViewById<MaterialButton>(R.id.buttonCheckLanguage).setOnClickListener { view ->
            showSnackbar(
                message = getString(R.string.snackbar_language, currentLanguageText.text),
                length = Snackbar.LENGTH_LONG,
                anchorView = view
            )
        }

        findViewById<FloatingActionButton>(R.id.fabAction).setOnClickListener {
            val message = when (activePageId) {
                R.id.nav_components -> getString(R.string.fab_component_message)
                R.id.nav_language -> getString(R.string.fab_language_message)
                else -> getString(R.string.fab_home_message)
            }

            showSnackbar(
                message = message,
                length = Snackbar.LENGTH_LONG,
                anchorView = bottomNavigation
            )
        }
    }

    private fun showPage(pageId: Int) {
        activePageId = pageId

        sectionHome.visibility = if (pageId == R.id.nav_home) View.VISIBLE else View.GONE
        sectionComponents.visibility = if (pageId == R.id.nav_components) View.VISIBLE else View.GONE
        sectionLanguage.visibility = if (pageId == R.id.nav_language) View.VISIBLE else View.GONE

        scrollView.post {
            scrollView.smoothScrollTo(0, 0)
        }
    }

    private fun saveIdentity() {
        val name = nameInput.text?.toString()?.trim().orEmpty()
        val nim = nimInput.text?.toString()?.trim().orEmpty()

        nameInputLayout.error = null
        nimInputLayout.error = null

        if (name.isEmpty() || nim.isEmpty()) {
            if (name.isEmpty()) {
                nameInputLayout.error = getString(R.string.error_required)
            }

            if (nim.isEmpty()) {
                nimInputLayout.error = getString(R.string.error_required)
            }

            return
        }

        preferences.edit {
            putString(KEY_NAME, name)
            putString(KEY_NIM, nim)
        }

        previewText.text = getString(R.string.preview_saved, name, nim)

        showSnackbar(
            message = getString(R.string.snackbar_saved),
            length = Snackbar.LENGTH_SHORT,
            anchorView = bottomNavigation
        )
    }

    private fun clearIdentity() {
        preferences.edit {
            clear()
        }

        nameInput.text?.clear()
        nimInput.text?.clear()

        nameInputLayout.error = null
        nimInputLayout.error = null

        previewText.text = getString(R.string.preview_empty)

        showSnackbar(
            message = getString(R.string.snackbar_cleared),
            length = Snackbar.LENGTH_SHORT,
            anchorView = bottomNavigation
        )
    }

    private fun loadSavedIdentity() {
        val name = preferences.getString(KEY_NAME, "").orEmpty()
        val nim = preferences.getString(KEY_NIM, "").orEmpty()

        if (name.isNotEmpty() && nim.isNotEmpty()) {
            nameInput.setText(name)
            nimInput.setText(nim)
            previewText.text = getString(R.string.preview_saved, name, nim)
        } else {
            previewText.text = getString(R.string.preview_empty)
        }
    }

    private fun updateCurrentLanguageText() {
        val locale = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            resources.configuration.locales[0]
        } else {
            @Suppress("DEPRECATION")
            resources.configuration.locale
        }

        currentLanguageText.text = locale.getDisplayName(locale)
    }

    private fun showSnackbar(
        message: String,
        length: Int = Snackbar.LENGTH_SHORT,
        anchorView: View = bottomNavigation
    ) {
        Snackbar.make(root, message, length)
            .setAnchorView(anchorView)
            .setAction(getString(R.string.snackbar_ok)) { }
            .show()
    }

    companion object {
        private const val KEY_NAME = "name"
        private const val KEY_NIM = "nim"
    }
}