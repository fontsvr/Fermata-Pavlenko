package me.aap.fermata.addon.web.yt;

import static android.view.ViewGroup.LayoutParams.MATCH_PARENT;

import android.content.Context;
import android.util.AttributeSet;
import android.view.SurfaceView;
import android.widget.FrameLayout;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import me.aap.fermata.media.engine.MediaEngine;
import me.aap.fermata.media.lib.MediaLib.PlayableItem;
import me.aap.fermata.ui.activity.MainActivityDelegate;
import me.aap.fermata.ui.view.VideoInfoView;
import me.aap.fermata.ui.view.VideoView;

/**
 * @author Andrey Pavlenko
 */
public class YoutubeVideoView extends VideoView {

	public YoutubeVideoView(Context context, AttributeSet attrs) {
		super(context, attrs);
	}

	@Override
	protected void init(Context context) {
		addView(new FrameLayout(context), new FrameLayout.LayoutParams(MATCH_PARENT, MATCH_PARENT));
		addInfoView(context);
	}

	@NonNull
	@Override
	public VideoInfoView getVideoInfoView() {
		return (VideoInfoView) getChildAt(1);
	}

	@Nullable
	@Override
	public SurfaceView getSubtitleSurface() {
		return null;
	}

	@Nullable
	@Override
	protected PlayableItem getScaleControlItem(MainActivityDelegate a, MediaEngine engine) {
		if (a.isCarActivity() || !isShown() || !(engine instanceof YoutubeMediaEngine youtube)) return null;
		var chrome = youtube.getWebView().getWebChromeClient();
		if ((chrome instanceof YoutubeChromeClient client) && (client.getFullScreenView() == this) &&
				client.isFullScreen() && client.usesFermataControls()) return engine.getSource();
		return null;
	}

	@Override
	protected int getScaleControlLabel(MediaEngine engine, PlayableItem item) {
		return ((YoutubeMediaEngine) engine).getWebView().getAddon().getScale().label;
	}

	@Override
	protected void advanceScaleControl(MediaEngine engine, PlayableItem item) {
		YoutubeWebView web = ((YoutubeMediaEngine) engine).getWebView();
		web.setScale(web.getAddon().getScale().next());
	}
}
