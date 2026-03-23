package defpackage;

import android.content.Context;
import android.content.Intent;
import defpackage.ik2;
import defpackage.t52;
import java.io.File;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ba0 {
    public final Context a;
    public final String b;
    public final ik2.c c;
    public final t52.e d;
    public final List e;
    public final boolean f;
    public final t52.d g;
    public final Executor h;
    public final Executor i;
    public final Intent j;
    public final boolean k;
    public final boolean l;
    private final Set m;
    public final String n;
    public final File o;
    public final Callable p;
    public final List q;
    public final List r;
    public final boolean s;

    public ba0(Context context, String str, ik2.c cVar, t52.e eVar, List list, boolean z, t52.d dVar, Executor executor, Executor executor2, Intent intent, boolean z2, boolean z3, Set set, String str2, File file, Callable callable, t52.f fVar, List list2, List list3) {
        v11.e(context, "context");
        v11.e(cVar, "sqliteOpenHelperFactory");
        v11.e(eVar, "migrationContainer");
        v11.e(dVar, "journalMode");
        v11.e(executor, "queryExecutor");
        v11.e(executor2, "transactionExecutor");
        v11.e(list2, "typeConverters");
        v11.e(list3, "autoMigrationSpecs");
        this.a = context;
        this.b = str;
        this.c = cVar;
        this.d = eVar;
        this.e = list;
        this.f = z;
        this.g = dVar;
        this.h = executor;
        this.i = executor2;
        this.j = intent;
        this.k = z2;
        this.l = z3;
        this.m = set;
        this.n = str2;
        this.o = file;
        this.p = callable;
        this.q = list2;
        this.r = list3;
        this.s = intent != null;
    }

    public boolean a(int i, int i2) {
        Set set;
        return (i <= i2 || !this.l) && this.k && ((set = this.m) == null || !set.contains(Integer.valueOf(i)));
    }
}
