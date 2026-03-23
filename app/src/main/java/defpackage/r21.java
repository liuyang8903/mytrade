package defpackage;

import android.os.Bundle;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class r21 {
    private final String a = "DIALOG_CANCELABLE";
    private final String b = "DIALOG_ASPECT_RATIO";
    private final String c = "DIALOG_SCALE";
    protected final Bundle d;

    public r21(Bundle bundle) {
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
