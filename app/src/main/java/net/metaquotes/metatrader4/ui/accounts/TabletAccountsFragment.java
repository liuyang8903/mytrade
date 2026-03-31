package net.metaquotes.metatrader4.ui.accounts;

import android.os.Bundle;
import android.view.View;
import defpackage.az2;
import defpackage.h53;
import defpackage.ir1;
import defpackage.is1;
import defpackage.jn0;
import defpackage.k61;
import java.util.UUID;
import net.metaquotes.metatrader4.R;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class TabletAccountsFragment extends az2 {
    @Override // defpackage.az2
    protected void B2(int i) {
        jn0 s2;
        super.B2(i);
        if (i != R.id.nav_tablet_accounts || (s2 = s2()) == null) {
            return;
        }
        s2.p();
    }

    @Override // defpackage.az2, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        k61.e(view, "view");
        super.n1(view, bundle);
        is1 q2 = q2();
        if (q2 != null) {
            q2.b(R.id.nav_tablet_accounts);
        }
        w2().d(R.id.content_right, R.id.nav_account_details, null);
    }

    @Override // defpackage.az2
    public ir1 r2() {
        return new h53(R.navigation.accounts, R.id.nav_accounts, R.id.nav_account_details);
    }

    @Override // defpackage.az2
    protected UUID x2() {
        UUID fromString = UUID.fromString("03C398C1-BF76-427E-B93D-6BB1534898A7");
        k61.d(fromString, "fromString(...)");
        return fromString;
    }
}
