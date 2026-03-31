package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.measurement.zzcl;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class vx3 extends ry3 {
    final /* synthetic */ String q;
    final /* synthetic */ String r;
    final /* synthetic */ Context s;
    final /* synthetic */ Bundle t;
    final /* synthetic */ kz3 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    vx3(kz3 kz3Var, String str, String str2, Context context, Bundle bundle) {
        super(kz3Var, true);
        this.u = kz3Var;
        this.q = str;
        this.r = str2;
        this.s = context;
        this.t = bundle;
    }

    @Override // defpackage.ry3
    public final void a() {
        boolean k;
        String str;
        String str2;
        String str3;
        ix3 ix3Var;
        ix3 ix3Var2;
        String str4;
        String str5;
        try {
            kz3 kz3Var = this.u;
            k = kz3.k(this.q, this.r);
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
            x42.l(this.s);
            kz3 kz3Var2 = this.u;
            kz3Var2.i = kz3Var2.p(this.s, true);
            ix3Var = this.u.i;
            if (ix3Var == null) {
                str4 = this.u.a;
                Log.w(str4, "Failed to connect to measurement client.");
                return;
            }
            int a = DynamiteModule.a(this.s, ModuleDescriptor.MODULE_ID);
            zzcl zzclVar = new zzcl(73000L, Math.max(a, r0), DynamiteModule.b(this.s, ModuleDescriptor.MODULE_ID) < a, str, str2, str3, this.t, i14.a(this.s));
            ix3Var2 = this.u.i;
            ((ix3) x42.l(ix3Var2)).initialize(qx1.V(this.s), zzclVar, this.m);
        } catch (Exception e) {
            this.u.h(e, true, false);
        }
    }
}
