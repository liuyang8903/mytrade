package net.metaquotes.metatrader4.ui;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import defpackage.az2;
import defpackage.h53;
import defpackage.i53;
import defpackage.ir1;
import defpackage.is1;
import defpackage.jn0;
import defpackage.js1;
import defpackage.k61;
import java.util.UUID;
import net.metaquotes.metatrader4.R;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class TabletChannelsFragment extends az2 {
    @Override // defpackage.az2
    protected void B2(int i) {
        jn0 s2;
        super.B2(i);
        if (i != R.id.nav_tablet_channels || (s2 = s2()) == null) {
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
            q2.b(R.id.nav_tablet_channels);
        }
    }

    @Override // defpackage.az2
    public ir1 r2() {
        return new h53(R.navigation.channels, R.id.nav_chat_dialogs_mt5, R.id.nav_choose_chat);
    }

    @Override // defpackage.az2
    public js1 u2() {
        Fragment g0 = M().g0(R.id.content);
        Fragment g02 = M().g0(R.id.content_right);
        if (g0 == null || g02 == null) {
            return null;
        }
        i53 i53Var = new i53(g0, g02, r2());
        i53.c(i53Var, L(), null, 2, null);
        return i53Var;
    }

    @Override // defpackage.az2
    protected UUID x2() {
        UUID fromString = UUID.fromString("0A5E52DF-67A4-47E6-8192-18F4B1CF035A");
        k61.d(fromString, "fromString(...)");
        return fromString;
    }
}
