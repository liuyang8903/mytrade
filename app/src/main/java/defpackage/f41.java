package defpackage;

import android.os.Bundle;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class f41 extends m71 {
    public f41(String str, int i) {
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

    public f41(String str, int i, int i2) {
        this(new Bundle());
        this.d.putString("INDICATOR_NAME", str);
        this.d.putInt("WINDOW_INDEX", i);
        this.d.putInt("INDICATOR_INDEX", i2);
    }

    public f41(Bundle bundle) {
        super(bundle);
    }
}
