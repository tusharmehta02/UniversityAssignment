package com.abhi.universityassignment.feature.details

import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.activity.viewModels
import androidx.core.content.IntentCompat
import androidx.core.graphics.drawable.DrawableCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.tushar.universityassignment.domain.model.University
import com.abhi.universityassignment.feature.details.databinding.ActivityDetailsBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class DetailsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailsBinding
    private val viewModel: DetailsViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val university = IntentCompat.getParcelableExtra(intent, EXTRA_UNIVERSITY, University::class.java)
        if (university == null) {
            finish()
            return
        }

        setSupportActionBar(binding.toolbar)
        binding.toolbar.navigationIcon?.let { DrawableCompat.setTint(it, Color.WHITE) }
        binding.toolbar.setNavigationOnClickListener { finish() }

        viewModel.handleIntent(DetailsIntent.LoadUniversity(university))
        observeState()

        binding.btnRefresh.setOnClickListener {
            setResult(RESULT_REFRESH)
            finish()
        }
    }

    private fun observeState() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.state.collect { state ->
                    state.university?.let(::renderUniversity)
                }
            }
        }
    }

    private fun renderUniversity(university: University) = with(binding) {
        tvName.text = university.name
        tvCountry.text = university.country
        tvStateProvince.text = university.stateProvince?.takeIf { it.isNotBlank() }
            ?: getString(R.string.not_available)
        tvDomains.text = university.domains.takeIf { it.isNotEmpty() }
            ?.joinToString("\n")
            ?: getString(R.string.not_available)
        tvWebPages.text = university.webPages.takeIf { it.isNotEmpty() }
            ?.joinToString("\n")
            ?: getString(R.string.not_available)
    }

    companion object {
        private const val EXTRA_UNIVERSITY = "extra_university"

        const val RESULT_REFRESH = 100

        fun newIntent(context: Context, university: University): Intent =
            Intent(context, DetailsActivity::class.java)
                .putExtra(EXTRA_UNIVERSITY, university)
    }
}
