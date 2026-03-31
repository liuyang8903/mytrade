package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import android.text.TextUtils;
import defpackage.jz3;
import defpackage.x42;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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
        jz3 jz3Var;
        synchronized (this.m) {
            try {
                try {
                    y7Var = this.r;
                    jz3Var = y7Var.d;
                } finally {
                    this.m.notify();
                }
            } catch (RemoteException e) {
                this.r.a.b().r().d("(legacy) Failed to get user properties; remote exception", null, this.n, e);
                this.m.set(Collections.EMPTY_LIST);
                atomicReference = this.m;
            }
            if (jz3Var == null) {
                y7Var.a.b().r().d("(legacy) Failed to get user properties; not connected to service", null, this.n, this.o);
                this.m.set(Collections.EMPTY_LIST);
                return;
            }
            if (TextUtils.isEmpty(null)) {
                x42.l(this.p);
                this.m.set(jz3Var.O(this.n, this.o, this.q, this.p));
            } else {
                this.m.set(jz3Var.m(null, this.n, this.o, this.q));
            }
            this.r.E();
            atomicReference = this.m;
            atomicReference.notify();
        }
    }
}
