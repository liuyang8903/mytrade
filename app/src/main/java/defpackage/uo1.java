package defpackage;

import android.os.Bundle;
import java.util.Arrays;
import java.util.HashSet;
import net.metaquotes.metatrader4.R;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class uo1 extends q21 {
    public uo1(boolean z) {
        this(new Bundle());
        this.d.putBoolean("IS_CHANGE", z);
        g(0.8d);
        i(70);
        j(new HashSet(Arrays.asList(Integer.valueOf(R.id.nav_otp_password), Integer.valueOf(R.id.nav_otp))));
    }

    public boolean k() {
        return this.d.getBoolean("IS_CHANGE");
    }

    public uo1(Bundle bundle) {
        super(bundle);
    }
}
