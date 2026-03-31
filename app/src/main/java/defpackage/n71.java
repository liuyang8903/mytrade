package defpackage;

import android.os.Bundle;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class n71 {
    private final String a = "DIALOG_CANCELABLE";
    private final String b = "DIALOG_ASPECT_RATIO";
    private final String c = "DIALOG_SCALE";
    protected final Bundle d;

    public n71(Bundle bundle) {
        if (bundle == null) {
            this.d = new Bundle();
        } else {
            this.d = bundle;
        }
    }

    public Bundle a() {
        return this.d;
    }

    protected void b(double d) {
        this.d.putDouble("DIALOG_ASPECT_RATIO", d);
    }

    protected void c(int i) {
        this.d.putInt("NAV_GRAPH", i);
    }

    protected void d(int i) {
        this.d.putInt("DIALOG_SCALE", i);
    }
}
