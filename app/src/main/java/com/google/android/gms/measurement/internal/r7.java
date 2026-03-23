package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import android.text.TextUtils;
import defpackage.fj3;
import defpackage.kw1;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class r7 implements Runnable {
    final /* synthetic */ AtomicReference m;
    final /* synthetic */ String n;
    final /* synthetic */ String o;
    final /* synthetic */ zzq p;
    final /* synthetic */ boolean q;
    final /* synthetic */ y7 r;

    r7(y7 y7Var, AtomicReference atomicReference, String str, String str2, String str3, zzq zzqVar, boolean z) {
        this.r = y7Var;
        this.m = atomicReference;
        this.n = str2;
        this.o = str3;
        this.p = zzqVar;
        this.q = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        y7 y7Var;
        fj3 fj3Var;
        synchronized (this.m) {
            try {
                try {
                    y7Var = this.r;
                    fj3Var = y7Var.d;
                } finally {
                    this.m.notify();
                }
            } catch (RemoteException e) {
                this.r.a.b().r().d("(legacy) Failed to get user properties; remote exception", null, this.n, e);
                this.m.set(Collections.EMPTY_LIST);
                atomicReference = this.m;
            }
            if (fj3Var == null) {
                y7Var.a.b().r().d("(legacy) Failed to get user properties; not connected to service", null, this.n, this.o);
                this.m.set(Collections.EMPTY_LIST);
                return;
            }
            if (TextUtils.isEmpty(null)) {
                kw1.l(this.p);
                this.m.set(fj3Var.O(this.n, this.o, this.q, this.p));
            } else {
                this.m.set(fj3Var.m(null, this.n, this.o, this.q));
            }
            this.r.E();
            atomicReference = this.m;
            atomicReference.notify();
        }
    }
}
