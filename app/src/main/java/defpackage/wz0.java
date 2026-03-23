package defpackage;

import android.os.Bundle;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class wz0 extends q21 {
    public wz0(String str, int i) {
        this(str, i, -1);
    }

    public int k() {
        return this.d.getInt("INDICATOR_INDEX", -1);
    }

    public String l() {
        return this.d.getString("INDICATOR_NAME");
    }

    public int m() {
        return this.d.getInt("WINDOW_INDEX", -1);
    }

    public wz0(String str, int i, int i2) {
        this(new Bundle());
        this.d.putString("INDICATOR_NAME", str);
        this.d.putInt("WINDOW_INDEX", i);
        this.d.putInt("INDICATOR_INDEX", i2);
    }

    public wz0(Bundle bundle) {
        super(bundle);
    }
}
