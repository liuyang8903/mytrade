package defpackage;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.media.MediaPlayer;
import java.io.IOException;
import net.metaquotes.metatrader4.tools.Journal;
import net.metaquotes.metatrader4.tools.Settings;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class as2 {
    private static MediaPlayer.OnCompletionListener a = new a();
    private static final String[] b;
    private static MediaPlayer[] c;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements MediaPlayer.OnCompletionListener {
        a() {
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            for (int i = 0; i < as2.c.length; i++) {
                if (as2.c[i] == mediaPlayer) {
                    as2.c[i] = null;
                }
            }
            mediaPlayer.release();
        }
    }

    static {
        String[] strArr = {"sound/ok.wav", "sound/err.wav", "sound/alert.wav", "sound/timeout.wav"};
        b = strArr;
        c = new MediaPlayer[strArr.length];
    }

    public static void b(int i, Context context) {
        if (context == null || !Settings.a("Trade.Sound", true) || i < 0) {
            return;
        }
        String[] strArr = b;
        if (i >= strArr.length) {
            return;
        }
        try {
            AssetManager assets = context.getAssets();
            if (assets == null) {
                return;
            }
            AssetFileDescriptor openFd = assets.openFd(strArr[i]);
            if (openFd == null) {
                Journal.add("Sound", "unable to open sound");
                return;
            }
            MediaPlayer mediaPlayer = new MediaPlayer();
            MediaPlayer mediaPlayer2 = c[i];
            if (mediaPlayer2 != null) {
                mediaPlayer2.release();
            }
            c[i] = mediaPlayer;
            mediaPlayer.setDataSource(openFd.getFileDescriptor(), openFd.getStartOffset(), openFd.getLength());
            openFd.close();
            mediaPlayer.prepare();
            mediaPlayer.setOnCompletionListener(a);
            mediaPlayer.start();
        } catch (IOException unused) {
            Journal.add("Sound", "i/o error when open sound");
        } catch (IllegalArgumentException | IllegalStateException unused2) {
            Journal.add("Sound", "error when open sound");
        } catch (SecurityException unused3) {
            Journal.add("Sound", "security error when open sound");
        }
    }
}
