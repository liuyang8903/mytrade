package defpackage;

import android.content.Context;
import android.content.Intent;
import defpackage.hw2;
import defpackage.sf2;
import java.io.File;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import net.metaquotes.channels.ChatMessage;
import okio.Segment;
import okio.internal.Buffer;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class zb0 {
    public final Context a;
    public final String b;
    public final hw2.c c;
    public final sf2.e d;
    public final List e;
    public final boolean f;
    public final sf2.d g;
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
    public final xg2 t;
    public final f90 u;
    public final boolean v;
    private boolean w;

    public zb0(Context context, String str, hw2.c cVar, sf2.e eVar, List list, boolean z, sf2.d dVar, Executor executor, Executor executor2, Intent intent, boolean z2, boolean z3, Set set, String str2, File file, Callable callable, sf2.f fVar, List list2, List list3, boolean z4, xg2 xg2Var, f90 f90Var) {
        k61.e(context, "context");
        k61.e(eVar, "migrationContainer");
        k61.e(dVar, "journalMode");
        k61.e(executor, "queryExecutor");
        k61.e(executor2, "transactionExecutor");
        k61.e(list2, "typeConverters");
        k61.e(list3, "autoMigrationSpecs");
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
        this.s = z4;
        this.t = xg2Var;
        this.u = f90Var;
        this.v = intent != null;
        this.w = true;
    }

    public static /* synthetic */ zb0 b(zb0 zb0Var, Context context, String str, hw2.c cVar, sf2.e eVar, List list, boolean z, sf2.d dVar, Executor executor, Executor executor2, Intent intent, boolean z2, boolean z3, Set set, String str2, File file, Callable callable, sf2.f fVar, List list2, List list3, boolean z4, xg2 xg2Var, f90 f90Var, int i, Object obj) {
        sf2.f fVar2;
        f90 f90Var2;
        xg2 xg2Var2;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        Context context2 = (i & 1) != 0 ? zb0Var.a : context;
        String str3 = (i & 2) != 0 ? zb0Var.b : str;
        hw2.c cVar2 = (i & 4) != 0 ? zb0Var.c : cVar;
        sf2.e eVar2 = (i & 8) != 0 ? zb0Var.d : eVar;
        List list4 = (i & 16) != 0 ? zb0Var.e : list;
        boolean z5 = (i & 32) != 0 ? zb0Var.f : z;
        sf2.d dVar2 = (i & 64) != 0 ? zb0Var.g : dVar;
        Executor executor3 = (i & ChatMessage.IS_IMAGE) != 0 ? zb0Var.h : executor;
        Executor executor4 = (i & ChatMessage.NOT_SENT) != 0 ? zb0Var.i : executor2;
        Intent intent2 = (i & ChatMessage.OVERRIDE) != 0 ? zb0Var.j : intent;
        boolean z6 = (i & Segment.SHARE_MINIMUM) != 0 ? zb0Var.k : z2;
        boolean z7 = (i & 2048) != 0 ? zb0Var.l : z3;
        Set set2 = (i & Buffer.SEGMENTING_THRESHOLD) != 0 ? zb0Var.m : set;
        String str4 = (i & Segment.SIZE) != 0 ? zb0Var.n : str2;
        Context context3 = context2;
        File file2 = (i & 16384) != 0 ? zb0Var.o : file;
        Callable callable2 = (i & 32768) != 0 ? zb0Var.p : callable;
        if ((i & 65536) != 0) {
            zb0Var.getClass();
            fVar2 = null;
        } else {
            fVar2 = fVar;
        }
        Callable callable3 = callable2;
        List list5 = (i & 131072) != 0 ? zb0Var.q : list2;
        List list6 = (i & 262144) != 0 ? zb0Var.r : list3;
        boolean z8 = (i & 524288) != 0 ? zb0Var.s : z4;
        xg2 xg2Var3 = (i & 1048576) != 0 ? zb0Var.t : xg2Var;
        if ((i & 2097152) != 0) {
            xg2Var2 = xg2Var3;
            f90Var2 = zb0Var.u;
        } else {
            f90Var2 = f90Var;
            xg2Var2 = xg2Var3;
        }
        return zb0Var.a(context3, str3, cVar2, eVar2, list4, z5, dVar2, executor3, executor4, intent2, z6, z7, set2, str4, file2, callable3, fVar2, list5, list6, z8, xg2Var2, f90Var2);
    }

    public final zb0 a(Context context, String str, hw2.c cVar, sf2.e eVar, List list, boolean z, sf2.d dVar, Executor executor, Executor executor2, Intent intent, boolean z2, boolean z3, Set set, String str2, File file, Callable callable, sf2.f fVar, List list2, List list3, boolean z4, xg2 xg2Var, f90 f90Var) {
        k61.e(context, "context");
        k61.e(eVar, "migrationContainer");
        k61.e(dVar, "journalMode");
        k61.e(executor, "queryExecutor");
        k61.e(executor2, "transactionExecutor");
        k61.e(list2, "typeConverters");
        k61.e(list3, "autoMigrationSpecs");
        return new zb0(context, str, cVar, eVar, list, z, dVar, executor, executor2, intent, z2, z3, set, str2, file, callable, fVar, list2, list3, z4, xg2Var, f90Var);
    }

    public final Set c() {
        return this.m;
    }

    public final boolean d() {
        return this.w;
    }

    public boolean e(int i, int i2) {
        return ql1.d(this, i, i2);
    }

    public final void f(boolean z) {
        this.w = z;
    }
}
