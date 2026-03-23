package net.metaquotes.metatrader4.ui;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import defpackage.al1;
import defpackage.os2;
import defpackage.ps2;
import defpackage.v11;
import defpackage.vk0;
import defpackage.vm2;
import defpackage.xl1;
import defpackage.yl1;
import java.util.UUID;
import net.metaquotes.metatrader4.R;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class TabletChannelsFragment extends vm2 {
    @Override // defpackage.vm2
    protected void B2(int i) {
        vk0 s2;
        super.B2(i);
        if (i != R.id.nav_tablet_channels || (s2 = s2()) == null) {
            return;
        }
        s2.p();
    }

    @Override // defpackage.vm2, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        v11.e(view, "view");
        super.n1(view, bundle);
        xl1 q2 = q2();
        if (q2 != null) {
            q2.b(R.id.nav_tablet_channels);
        }
    }

    @Override // defpackage.vm2
    public al1 r2() {
        return new os2(R.navigation.channels, R.id.nav_chat_dialogs_mt5, R.id.nav_choose_chat);
    }

    @Override // defpackage.vm2
    public yl1 u2() {
        Fragment g0 = M().g0(R.id.content);
        Fragment g02 = M().g0(R.id.content_right);
        if (g0 == null || g02 == null) {
            return null;
        }
        ps2 ps2Var = new ps2(g0, g02, r2());
        ps2.c(ps2Var, L(), null, 2, null);
        return ps2Var;
    }

    @Override // defpackage.vm2
    protected UUID x2() {
        UUID fromString = UUID.fromString("0A5E52DF-67A4-47E6-8192-18F4B1CF035A");
        v11.d(fromString, "fromString(...)");
        return fromString;
    }
}
