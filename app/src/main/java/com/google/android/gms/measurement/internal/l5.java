package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.zzcl;
import defpackage.kw1;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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
        kw1.l(context);
        Context applicationContext = context.getApplicationContext();
        kw1.l(applicationContext);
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
