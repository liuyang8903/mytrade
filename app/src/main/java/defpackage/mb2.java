package defpackage;

import android.os.Bundle;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class mb2 extends q21 {
    public mb2(String str, String str2, int i) {
        super(new Bundle());
        this.d.putString("LOG_PATH", str);
        this.d.putString("HINT", str2);
        this.d.putInt("MIN_WIDTH", i);
    }

    public String k() {
        return this.d.getString("HINT");
    }

    public String l() {
        return this.d.getString("LOG_PATH");
    }

    public int m() {
        return this.d.getInt("MIN_WIDTH", 0);
    }

    public mb2(Bundle bundle) {
        super(bundle);
    }
}
