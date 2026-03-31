package net.metaquotes.channels;

import android.os.Bundle;
import defpackage.cp1;
import defpackage.ma2;
import defpackage.ob1;
import defpackage.qp1;
import defpackage.y91;
import defpackage.zx1;
import java.util.Locale;
import net.metaquotes.channels.h2;
import net.metaquotes.channels.k2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class h2 implements k2 {
    public static /* synthetic */ void b(k2.a aVar, Object obj) {
        y91 y91Var = (y91) obj;
        if (aVar != null) {
            aVar.a(y91Var.a());
        }
    }

    @Override // net.metaquotes.channels.k2
    public void a(ob1 ob1Var, qp1 qp1Var, Locale locale, final k2.a aVar) {
        cp1 u = qp1Var.u();
        if (u == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("INITIAL_LANGUAGE", locale == null ? null : locale.toString());
        bundle.putInt("BACK_STACK_ENTRY", u.e().r());
        u.m().c("language").j(ob1Var, new zx1() { // from class: un1
            @Override // defpackage.zx1
            public final void d(Object obj) {
                h2.b(k2.a.this, obj);
            }
        });
        qp1Var.K(ma2.M2, bundle);
    }
}
