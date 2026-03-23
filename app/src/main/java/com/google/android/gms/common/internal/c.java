package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Scope;
import defpackage.b50;
import defpackage.kq1;
import defpackage.kw1;
import defpackage.m00;
import defpackage.u5;
import defpackage.ut0;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class c extends b implements u5.f {
    private final m00 F;
    private final Set G;
    private final Account H;

    protected c(Context context, Looper looper, int i, m00 m00Var, ut0.a aVar, ut0.b bVar) {
        this(context, looper, i, m00Var, (b50) aVar, (kq1) bVar);
    }

    private final Set k0(Set set) {
        Set j0 = j0(set);
        Iterator it = j0.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                throw new IllegalStateException("Expanding scopes is not permitted, use implied scopes instead");
            }
        }
        return j0;
    }

    @Override // com.google.android.gms.common.internal.b
    protected final Set B() {
        return this.G;
    }

    @Override // u5.f
    public Set a() {
        return n() ? this.G : Collections.EMPTY_SET;
    }

    protected final m00 i0() {
        return this.F;
    }

    @Override // com.google.android.gms.common.internal.b
    public final Account t() {
        return this.H;
    }

    @Override // com.google.android.gms.common.internal.b
    protected Executor v() {
        return null;
    }

    protected c(Context context, Looper looper, int i, m00 m00Var, b50 b50Var, kq1 kq1Var) {
        this(context, looper, d.a(context), com.google.android.gms.common.a.m(), i, m00Var, (b50) kw1.l(b50Var), (kq1) kw1.l(kq1Var));
    }

    protected c(Context context, Looper looper, d dVar, com.google.android.gms.common.a aVar, int i, m00 m00Var, b50 b50Var, kq1 kq1Var) {
        super(context, looper, dVar, aVar, i, b50Var == null ? null : new f(b50Var), kq1Var != null ? new g(kq1Var) : null, m00Var.j());
        this.F = m00Var;
        this.H = m00Var.a();
        this.G = k0(m00Var.d());
    }

    protected Set j0(Set set) {
        return set;
    }
}
