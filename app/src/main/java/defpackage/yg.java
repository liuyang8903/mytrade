package defpackage;

import android.os.Bundle;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class yg extends q21 {
    public yg(String str) {
        this(new Bundle());
        this.d.putString("COMPANY", str);
        g(0.8d);
        i(80);
    }

    public String k() {
        return this.d.getString("COMPANY", null);
    }

    public yg(Bundle bundle) {
        super(bundle);
    }
}
