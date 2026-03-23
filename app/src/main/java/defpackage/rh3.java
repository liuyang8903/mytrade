package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.measurement.zzcl;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class rh3 extends ni3 {
    final /* synthetic */ String q;
    final /* synthetic */ String r;
    final /* synthetic */ Context s;
    final /* synthetic */ Bundle t;
    final /* synthetic */ gj3 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    rh3(gj3 gj3Var, String str, String str2, Context context, Bundle bundle) {
        super(gj3Var, true);
        this.u = gj3Var;
        this.q = str;
        this.r = str2;
        this.s = context;
        this.t = bundle;
    }

    @Override // defpackage.ni3
    public final void a() {
        boolean k;
        String str;
        String str2;
        String str3;
        eh3 eh3Var;
        eh3 eh3Var2;
        String str4;
        String str5;
        try {
            gj3 gj3Var = this.u;
            k = gj3.k(this.q, this.r);
            if (k) {
                String str6 = this.r;
                String str7 = this.q;
                str5 = this.u.a;
                str3 = str6;
                str2 = str7;
                str = str5;
            } else {
                str = null;
                str2 = null;
                str3 = null;
            }
            kw1.l(this.s);
            gj3 gj3Var2 = this.u;
            gj3Var2.i = gj3Var2.p(this.s, true);
            eh3Var = this.u.i;
            if (eh3Var == null) {
                str4 = this.u.a;
                Log.w(str4, "Failed to connect to measurement client.");
                return;
            }
            int a = DynamiteModule.a(this.s, ModuleDescriptor.MODULE_ID);
            zzcl zzclVar = new zzcl(73000L, Math.max(a, r0), DynamiteModule.b(this.s, ModuleDescriptor.MODULE_ID) < a, str, str2, str3, this.t, el3.a(this.s));
            eh3Var2 = this.u.i;
            ((eh3) kw1.l(eh3Var2)).initialize(rp1.V(this.s), zzclVar, this.m);
        } catch (Exception e) {
            this.u.h(e, true, false);
        }
    }
}
