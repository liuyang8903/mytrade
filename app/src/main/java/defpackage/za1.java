package defpackage;

import android.content.ActivityNotFoundException;
import android.content.Context;
import net.metaquotes.metatrader4.tools.Journal;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class za1 implements yz2 {
    private final ny1 a;

    public za1(ny1 ny1Var) {
        this.a = ny1Var;
    }

    private boolean c(Context context, String str, boolean z) {
        try {
            ((bh1) this.a.get()).h(str).a(z).f(context);
            return true;
        } catch (ActivityNotFoundException unused) {
            Journal.add("WebBrowser", "No browser to show site");
            return false;
        } catch (SecurityException e) {
            Journal.add("WebBrowser", "Unable to start activity: " + e.getMessage());
            return false;
        }
    }

    @Override // defpackage.yz2
    public boolean a(Context context, String str) {
        return c(context, str, false);
    }

    public boolean b(Context context, String str) {
        return c(context, str, true);
    }
}
