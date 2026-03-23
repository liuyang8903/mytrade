package androidx.room;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import androidx.room.d;
import defpackage.dc1;
import defpackage.e21;
import defpackage.hk2;
import defpackage.j10;
import defpackage.lk2;
import defpackage.qu2;
import defpackage.sa0;
import defpackage.sd2;
import defpackage.t52;
import defpackage.v00;
import defpackage.v11;
import defpackage.v9;
import defpackage.w72;
import defpackage.yf2;
import defpackage.yi2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Lock;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class d {
    public static final a q = new a(null);
    private static final String[] r = {"UPDATE", "DELETE", "INSERT"};
    private final t52 a;
    private final Map b;
    private final Map c;
    private final Map d;
    private final String[] e;
    private v9 f;
    private final AtomicBoolean g;
    private volatile boolean h;
    private volatile lk2 i;
    private final b j;
    private final e21 k;
    private final w72 l;
    private androidx.room.e m;
    private final Object n;
    private final Object o;
    public final Runnable p;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        public final void a(hk2 hk2Var) {
            v11.e(hk2Var, "database");
            if (hk2Var.Y()) {
                hk2Var.E();
            } else {
                hk2Var.f();
            }
        }

        public final String b(String str, String str2) {
            v11.e(str, "tableName");
            v11.e(str2, "triggerType");
            return "`room_table_modification_trigger_" + str + '_' + str2 + '`';
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class b {
        public static final a e = new a(null);
        private final long[] a;
        private final boolean[] b;
        private final int[] c;
        private boolean d;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        public static final class a {
            public /* synthetic */ a(sa0 sa0Var) {
                this();
            }

            private a() {
            }
        }

        public b(int i) {
            this.a = new long[i];
            this.b = new boolean[i];
            this.c = new int[i];
        }

        public final int[] a() {
            synchronized (this) {
                try {
                    if (!this.d) {
                        return null;
                    }
                    long[] jArr = this.a;
                    int length = jArr.length;
                    int i = 0;
                    int i2 = 0;
                    while (i < length) {
                        int i3 = i2 + 1;
                        int i4 = 1;
                        boolean z = jArr[i] > 0;
                        boolean[] zArr = this.b;
                        if (z != zArr[i2]) {
                            int[] iArr = this.c;
                            if (!z) {
                                i4 = 2;
                            }
                            iArr[i2] = i4;
                        } else {
                            this.c[i2] = 0;
                        }
                        zArr[i2] = z;
                        i++;
                        i2 = i3;
                    }
                    this.d = false;
                    return (int[]) this.c.clone();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final boolean b(int... iArr) {
            boolean z;
            v11.e(iArr, "tableIds");
            synchronized (this) {
                try {
                    z = false;
                    for (int i : iArr) {
                        long[] jArr = this.a;
                        long j = jArr[i];
                        jArr[i] = 1 + j;
                        if (j == 0) {
                            z = true;
                            this.d = true;
                        }
                    }
                    qu2 qu2Var = qu2.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return z;
        }

        public final boolean c(int... iArr) {
            boolean z;
            v11.e(iArr, "tableIds");
            synchronized (this) {
                try {
                    z = false;
                    for (int i : iArr) {
                        long[] jArr = this.a;
                        long j = jArr[i];
                        jArr[i] = j - 1;
                        if (j == 1) {
                            z = true;
                            this.d = true;
                        }
                    }
                    qu2 qu2Var = qu2.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return z;
        }

        public final void d() {
            synchronized (this) {
                Arrays.fill(this.b, false);
                this.d = true;
                qu2 qu2Var = qu2.a;
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static abstract class c {
        private final String[] a;

        public c(String[] strArr) {
            v11.e(strArr, "tables");
            this.a = strArr;
        }

        public final String[] a() {
            return this.a;
        }

        public boolean b() {
            return false;
        }

        public abstract void c(Set set);
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    /* renamed from: androidx.room.d$d, reason: collision with other inner class name */
    public static final class C0043d {
        private final c a;
        private final int[] b;
        private final String[] c;
        private final Set d;

        public C0043d(c cVar, int[] iArr, String[] strArr) {
            v11.e(cVar, "observer");
            v11.e(iArr, "tableIds");
            v11.e(strArr, "tableNames");
            this.a = cVar;
            this.b = iArr;
            this.c = strArr;
            this.d = !(strArr.length == 0) ? sd2.c(strArr[0]) : sd2.d();
            if (iArr.length != strArr.length) {
                throw new IllegalStateException("Check failed.");
            }
        }

        public final int[] a() {
            return this.b;
        }

        public final void b(Set set) {
            Set d;
            v11.e(set, "invalidatedTablesIds");
            int[] iArr = this.b;
            int length = iArr.length;
            if (length != 0) {
                int i = 0;
                if (length != 1) {
                    Set b = sd2.b();
                    int[] iArr2 = this.b;
                    int length2 = iArr2.length;
                    int i2 = 0;
                    while (i < length2) {
                        int i3 = i2 + 1;
                        if (set.contains(Integer.valueOf(iArr2[i]))) {
                            b.add(this.c[i2]);
                        }
                        i++;
                        i2 = i3;
                    }
                    d = sd2.a(b);
                } else {
                    d = set.contains(Integer.valueOf(iArr[0])) ? this.d : sd2.d();
                }
            } else {
                d = sd2.d();
            }
            if (d.isEmpty()) {
                return;
            }
            this.a.c(d);
        }

        public final void c(String[] strArr) {
            Set d;
            v11.e(strArr, "tables");
            int length = this.c.length;
            if (length == 0) {
                d = sd2.d();
            } else if (length == 1) {
                int length2 = strArr.length;
                int i = 0;
                while (true) {
                    if (i >= length2) {
                        d = sd2.d();
                        break;
                    } else {
                        if (yi2.r(strArr[i], this.c[0], true)) {
                            d = this.d;
                            break;
                        }
                        i++;
                    }
                }
            } else {
                Set b = sd2.b();
                for (String str : strArr) {
                    for (String str2 : this.c) {
                        if (yi2.r(str2, str, true)) {
                            b.add(str2);
                        }
                    }
                }
                d = sd2.a(b);
            }
            if (d.isEmpty()) {
                return;
            }
            this.a.c(d);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class e implements Runnable {
        e() {
        }

        private final Set a() {
            d dVar = d.this;
            Set b = sd2.b();
            Cursor A = t52.A(dVar.f(), new yf2("SELECT * FROM room_table_modification_log WHERE invalidated = 1;"), null, 2, null);
            while (A.moveToNext()) {
                try {
                    b.add(Integer.valueOf(A.getInt(0)));
                } finally {
                }
            }
            qu2 qu2Var = qu2.a;
            v00.a(A, null);
            Set a = sd2.a(b);
            if (a.isEmpty()) {
                return a;
            }
            if (d.this.e() == null) {
                throw new IllegalStateException("Required value was null.");
            }
            lk2 e = d.this.e();
            if (e == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            e.t();
            return a;
        }

        /* JADX WARN: Code restructure failed: missing block: B:30:0x0080, code lost:
        
            if (r0 != null) goto L26;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0082, code lost:
        
            r0.e();
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x00c4, code lost:
        
            if (r2.isEmpty() != false) goto L72;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x00c6, code lost:
        
            r0 = r4.m.g();
            r1 = r4.m;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x00ce, code lost:
        
            monitor-enter(r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x00cf, code lost:
        
            r1 = r1.g().iterator();
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x00db, code lost:
        
            if (r1.hasNext() == false) goto L69;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x00dd, code lost:
        
            ((androidx.room.d.C0043d) ((java.util.Map.Entry) r1.next()).getValue()).b(r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x00ef, code lost:
        
            r1 = defpackage.qu2.a;
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x00f1, code lost:
        
            monitor-exit(r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:?, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x00ed, code lost:
        
            r1 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x00f4, code lost:
        
            throw r1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:?, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:62:0x00a6, code lost:
        
            if (r0 == null) goto L44;
         */
        /* JADX WARN: Code restructure failed: missing block: B:66:0x00bd, code lost:
        
            if (r0 == null) goto L44;
         */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                Method dump skipped, instructions count: 261
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.room.d.e.run():void");
        }
    }

    public d(t52 t52Var, Map map, Map map2, String... strArr) {
        String str;
        v11.e(t52Var, "database");
        v11.e(map, "shadowTablesMap");
        v11.e(map2, "viewTables");
        v11.e(strArr, "tableNames");
        this.a = t52Var;
        this.b = map;
        this.c = map2;
        this.g = new AtomicBoolean(false);
        this.j = new b(strArr.length);
        this.k = new e21(t52Var);
        this.l = new w72();
        this.n = new Object();
        this.o = new Object();
        this.d = new LinkedHashMap();
        int length = strArr.length;
        String[] strArr2 = new String[length];
        for (int i = 0; i < length; i++) {
            String str2 = strArr[i];
            Locale locale = Locale.US;
            v11.d(locale, "US");
            String lowerCase = str2.toLowerCase(locale);
            v11.d(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            this.d.put(lowerCase, Integer.valueOf(i));
            String str3 = (String) this.b.get(strArr[i]);
            if (str3 != null) {
                v11.d(locale, "US");
                str = str3.toLowerCase(locale);
                v11.d(str, "this as java.lang.String).toLowerCase(locale)");
            } else {
                str = null;
            }
            if (str != null) {
                lowerCase = str;
            }
            strArr2[i] = lowerCase;
        }
        this.e = strArr2;
        for (Map.Entry entry : this.b.entrySet()) {
            String str4 = (String) entry.getValue();
            Locale locale2 = Locale.US;
            v11.d(locale2, "US");
            String lowerCase2 = str4.toLowerCase(locale2);
            v11.d(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
            if (this.d.containsKey(lowerCase2)) {
                String str5 = (String) entry.getKey();
                v11.d(locale2, "US");
                String lowerCase3 = str5.toLowerCase(locale2);
                v11.d(lowerCase3, "this as java.lang.String).toLowerCase(locale)");
                Map map3 = this.d;
                map3.put(lowerCase3, dc1.i(map3, lowerCase2));
            }
        }
        this.p = new e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l() {
        synchronized (this.o) {
            this.h = false;
            this.j.d();
            lk2 lk2Var = this.i;
            if (lk2Var != null) {
                lk2Var.close();
                qu2 qu2Var = qu2.a;
            }
        }
    }

    private final String[] o(String[] strArr) {
        Set b2 = sd2.b();
        for (String str : strArr) {
            Map map = this.c;
            Locale locale = Locale.US;
            v11.d(locale, "US");
            String lowerCase = str.toLowerCase(locale);
            v11.d(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            if (map.containsKey(lowerCase)) {
                Map map2 = this.c;
                v11.d(locale, "US");
                String lowerCase2 = str.toLowerCase(locale);
                v11.d(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
                Object obj = map2.get(lowerCase2);
                v11.b(obj);
                b2.addAll((Collection) obj);
            } else {
                b2.add(str);
            }
        }
        return (String[]) sd2.a(b2).toArray(new String[0]);
    }

    private final void r(hk2 hk2Var, int i) {
        hk2Var.o("INSERT OR IGNORE INTO room_table_modification_log VALUES(" + i + ", 0)");
        String str = this.e[i];
        for (String str2 : r) {
            String str3 = "CREATE TEMP TRIGGER IF NOT EXISTS " + q.b(str, str2) + " AFTER " + str2 + " ON `" + str + "` BEGIN UPDATE room_table_modification_log SET invalidated = 1 WHERE table_id = " + i + " AND invalidated = 0; END";
            v11.d(str3, "StringBuilder().apply(builderAction).toString()");
            hk2Var.o(str3);
        }
    }

    private final void s(hk2 hk2Var, int i) {
        String str = this.e[i];
        for (String str2 : r) {
            String str3 = "DROP TRIGGER IF EXISTS " + q.b(str, str2);
            v11.d(str3, "StringBuilder().apply(builderAction).toString()");
            hk2Var.o(str3);
        }
    }

    public void c(c cVar) {
        C0043d c0043d;
        v11.e(cVar, "observer");
        String[] o = o(cVar.a());
        ArrayList arrayList = new ArrayList(o.length);
        for (String str : o) {
            Map map = this.d;
            Locale locale = Locale.US;
            v11.d(locale, "US");
            String lowerCase = str.toLowerCase(locale);
            v11.d(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            Integer num = (Integer) map.get(lowerCase);
            if (num == null) {
                throw new IllegalArgumentException("There is no table with name " + str);
            }
            arrayList.add(num);
        }
        int[] n0 = j10.n0(arrayList);
        C0043d c0043d2 = new C0043d(cVar, n0, o);
        synchronized (this.l) {
            c0043d = (C0043d) this.l.l(cVar, c0043d2);
        }
        if (c0043d == null && this.j.b(Arrays.copyOf(n0, n0.length))) {
            t();
        }
    }

    public final boolean d() {
        if (!this.a.y()) {
            return false;
        }
        if (!this.h) {
            this.a.n().H();
        }
        if (this.h) {
            return true;
        }
        Log.e("ROOM", "database is not initialized even though it is open");
        return false;
    }

    public final lk2 e() {
        return this.i;
    }

    public final t52 f() {
        return this.a;
    }

    public final w72 g() {
        return this.l;
    }

    public final AtomicBoolean h() {
        return this.g;
    }

    public final Map i() {
        return this.d;
    }

    public final void j(hk2 hk2Var) {
        v11.e(hk2Var, "database");
        synchronized (this.o) {
            if (this.h) {
                Log.e("ROOM", "Invalidation tracker is initialized twice :/.");
                return;
            }
            hk2Var.o("PRAGMA temp_store = MEMORY;");
            hk2Var.o("PRAGMA recursive_triggers='ON';");
            hk2Var.o("CREATE TEMP TABLE room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
            u(hk2Var);
            this.i = hk2Var.u("UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1");
            this.h = true;
            qu2 qu2Var = qu2.a;
        }
    }

    public final void k(String... strArr) {
        v11.e(strArr, "tables");
        synchronized (this.l) {
            try {
                for (Map.Entry entry : this.l) {
                    v11.d(entry, "(observer, wrapper)");
                    c cVar = (c) entry.getKey();
                    C0043d c0043d = (C0043d) entry.getValue();
                    if (!cVar.b()) {
                        c0043d.c(strArr);
                    }
                }
                qu2 qu2Var = qu2.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void m() {
        if (this.g.compareAndSet(false, true)) {
            v9 v9Var = this.f;
            if (v9Var != null) {
                v9Var.j();
            }
            this.a.o().execute(this.p);
        }
    }

    public void n(c cVar) {
        C0043d c0043d;
        v11.e(cVar, "observer");
        synchronized (this.l) {
            c0043d = (C0043d) this.l.m(cVar);
        }
        if (c0043d != null) {
            b bVar = this.j;
            int[] a2 = c0043d.a();
            if (bVar.c(Arrays.copyOf(a2, a2.length))) {
                t();
            }
        }
    }

    public final void p(v9 v9Var) {
        v11.e(v9Var, "autoCloser");
        this.f = v9Var;
        v9Var.l(new Runnable() { // from class: f21
            @Override // java.lang.Runnable
            public final void run() {
                d.this.l();
            }
        });
    }

    public final void q(Context context, String str, Intent intent) {
        v11.e(context, "context");
        v11.e(str, "name");
        v11.e(intent, "serviceIntent");
        this.m = new androidx.room.e(context, str, intent, this, this.a.o());
    }

    public final void t() {
        if (this.a.y()) {
            u(this.a.n().H());
        }
    }

    public final void u(hk2 hk2Var) {
        v11.e(hk2Var, "database");
        if (hk2Var.U()) {
            return;
        }
        try {
            Lock l = this.a.l();
            l.lock();
            try {
                synchronized (this.n) {
                    int[] a2 = this.j.a();
                    if (a2 != null) {
                        q.a(hk2Var);
                        try {
                            int length = a2.length;
                            int i = 0;
                            int i2 = 0;
                            while (i < length) {
                                int i3 = a2[i];
                                int i4 = i2 + 1;
                                if (i3 == 1) {
                                    r(hk2Var, i2);
                                } else if (i3 == 2) {
                                    s(hk2Var, i2);
                                }
                                i++;
                                i2 = i4;
                            }
                            hk2Var.B();
                            hk2Var.K();
                            qu2 qu2Var = qu2.a;
                        } catch (Throwable th) {
                            hk2Var.K();
                            throw th;
                        }
                    }
                }
            } finally {
                l.unlock();
            }
        } catch (SQLiteException e2) {
            Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e2);
        } catch (IllegalStateException e3) {
            Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e3);
        }
    }
}
