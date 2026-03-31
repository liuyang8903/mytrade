package defpackage;

import android.os.Bundle;
import java.util.Arrays;
import java.util.HashSet;
import net.metaquotes.metatrader4.R;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class tw1 extends m71 {
    public tw1(boolean z) {
        this(new Bundle());
        this.d.putBoolean("IS_CHANGE", z);
        g(0.8d);
        i(70);
        j(new HashSet(Arrays.asList(Integer.valueOf(R.id.nav_otp_password), Integer.valueOf(R.id.nav_otp))));
    }

    public boolean k() {
        return this.d.getBoolean("IS_CHANGE");
    }

    public tw1(Bundle bundle) {
        super(bundle);
    }
}
