package net.metaquotes.metatrader4.ui.mail;

import android.os.Bundle;
import android.view.View;
import defpackage.al1;
import defpackage.os2;
import defpackage.v11;
import defpackage.vk0;
import defpackage.vm2;
import defpackage.xl1;
import java.util.UUID;
import net.metaquotes.metatrader4.R;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class TabletMailboxFragment extends vm2 {
    @Override // defpackage.vm2
    protected void B2(int i) {
        vk0 s2;
        super.B2(i);
        if (i != R.id.nav_tablet_mailbox || (s2 = s2()) == null) {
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
            q2.b(R.id.nav_tablet_mailbox);
        }
    }

    @Override // defpackage.vm2
    public al1 r2() {
        return new os2(R.navigation.mailbox, R.id.nav_mailbox, R.id.nav_stub);
    }

    @Override // defpackage.vm2
    protected UUID x2() {
        UUID fromString = UUID.fromString("EEBBE1C8-F50C-4655-8747-E974DA099E94");
        v11.d(fromString, "fromString(...)");
        return fromString;
    }
}
