package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Scope;
import defpackage.f10;
import defpackage.ly1;
import defpackage.v5;
import defpackage.x42;
import defpackage.yx0;
import defpackage.z50;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class c extends b implements v5.f {
    private final f10 F;
    private final Set G;
    private final Account H;

    protected c(Context context, Looper looper, int i, f10 f10Var, yx0.a aVar, yx0.b bVar) {
        this(context, looper, i, f10Var, (z50) aVar, (ly1) bVar);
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

    @Override // v5.f
    public Set a() {
        return n() ? this.G : Collections.EMPTY_SET;
    }

    protected final f10 i0() {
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

    protected c(Context context, Looper looper, int i, f10 f10Var, z50 z50Var, ly1 ly1Var) {
        this(context, looper, d.a(context), com.google.android.gms.common.a.m(), i, f10Var, (z50) x42.l(z50Var), (ly1) x42.l(ly1Var));
    }

    protected c(Context context, Looper looper, d dVar, com.google.android.gms.common.a aVar, int i, f10 f10Var, z50 z50Var, ly1 ly1Var) {
        super(context, looper, dVar, aVar, i, z50Var == null ? null : new f(z50Var), ly1Var != null ? new g(ly1Var) : null, f10Var.j());
        this.F = f10Var;
        this.H = f10Var.a();
        this.G = k0(f10Var.d());
    }

    protected Set j0(Set set) {
        return set;
    }
}
