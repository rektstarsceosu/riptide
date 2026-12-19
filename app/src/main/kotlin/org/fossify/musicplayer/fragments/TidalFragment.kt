package org.fossify.musicplayer.fragments

import android.app.Activity
import android.content.Context
import android.util.AttributeSet
import org.fossify.commons.activities.BaseSimpleActivity
import org.fossify.commons.dialogs.PermissionRequiredDialog
import org.fossify.commons.extensions.*
import org.fossify.commons.helpers.ensureBackgroundThread
import org.fossify.musicplayer.R
import org.fossify.musicplayer.activities.SimpleActivity
import org.fossify.musicplayer.adapters.TracksAdapter
import org.fossify.musicplayer.databinding.FragmentTracksBinding
import org.fossify.musicplayer.dialogs.ChangeSortingDialog
import org.fossify.musicplayer.extensions.audioHelper
import org.fossify.musicplayer.extensions.config
import org.fossify.musicplayer.extensions.mediaScanner
import org.fossify.musicplayer.extensions.viewBinding
import org.fossify.musicplayer.helpers.TAB_TRACKS
import org.fossify.musicplayer.models.Track
import org.fossify.musicplayer.models.sortSafely
import org.fossify.musicplayer.databinding.FragmentTidalBinding

class TidalFragment(context: Context, attributeSet: AttributeSet) :
MyViewPagerFragment(context, attributeSet) {
    private val binding by viewBinding(FragmentTidalBinding::bind)

        override fun setupFragment(activity: BaseSimpleActivity) {}
        override fun finishActMode() {}
        override fun onSearchQueryChanged(text: String) {}
        override fun onSearchClosed() {}
        override fun onSortOpen(activity: SimpleActivity) {}   // must stay empty
        override fun setupColors(textColor: Int, adjustedPrimaryColor: Int) {
            binding.tidalPlaceholder.setTextColor(textColor)
        }
}
