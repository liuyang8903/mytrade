package net.metaquotes.channels;

import android.os.Bundle;
import defpackage.a51;
import defpackage.c12;
import defpackage.ij1;
import defpackage.p61;
import defpackage.ui1;
import defpackage.yp1;
import java.util.Locale;
import net.metaquotes.channels.g2;
import net.metaquotes.channels.k2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class g2 implements k2 {
    public static /* synthetic */ void b(k2.a aVar, Object obj) {
        a51 a51Var = (a51) obj;
        if (aVar != null) {
            aVar.a(a51Var.a());
        }
    }

    @Override // net.metaquotes.channels.k2
    public void a(p61 p61Var, ij1 ij1Var, Locale locale, final k2.a aVar) {
        ui1 u = ij1Var.u();
        if (u == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("INITIAL_LANGUAGE", locale == null ? null : locale.toString());
        bundle.putInt("BACK_STACK_ENTRY", u.e().s());
        u.m().c("language").j(p61Var, new yp1() { // from class: th1
            @Override // defpackage.yp1
            public final void d(Object obj) {
                g2.b(k2.a.this, obj);
            }
        });
        ij1Var.K(c12.R2, bundle);
    }
}
