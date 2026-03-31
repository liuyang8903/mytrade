package defpackage;

import android.content.ActivityNotFoundException;
import android.content.Context;
import net.metaquotes.metatrader4.tools.Journal;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class bg1 implements td3 {
    private final y72 a;

    public bg1(y72 y72Var) {
        this.a = y72Var;
    }

    private boolean c(Context context, String str, boolean z) {
        try {
            ((cn1) this.a.get()).h(str).a(z).f(context);
            return true;
        } catch (ActivityNotFoundException unused) {
            Journal.add("WebBrowser", "No browser to show site");
            return false;
        } catch (SecurityException e) {
            Journal.add("WebBrowser", "Unable to start activity: " + e.getMessage());
            return false;
        }
    }

    @Override // defpackage.td3
    public boolean a(Context context, String str) {
        return c(context, str, false);
    }

    public boolean b(Context context, String str) {
        return c(context, str, true);
    }
}
