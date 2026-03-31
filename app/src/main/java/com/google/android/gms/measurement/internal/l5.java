package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.zzcl;
import defpackage.x42;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class l5 {
    final Context a;
    String b;
    String c;
    String d;
    Boolean e;
    long f;
    zzcl g;
    boolean h;
    final Long i;
    String j;

    public l5(Context context, zzcl zzclVar, Long l) {
        this.h = true;
        x42.l(context);
        Context applicationContext = context.getApplicationContext();
        x42.l(applicationContext);
        this.a = applicationContext;
        this.i = l;
        if (zzclVar != null) {
            this.g = zzclVar;
            this.b = zzclVar.r;
            this.c = zzclVar.q;
            this.d = zzclVar.p;
            this.h = zzclVar.o;
            this.f = zzclVar.n;
            this.j = zzclVar.t;
            Bundle bundle = zzclVar.s;
            if (bundle != null) {
                this.e = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled", true));
            }
        }
    }
}
