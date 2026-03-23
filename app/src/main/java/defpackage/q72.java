package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import defpackage.el2;
import defpackage.kj0;
import defpackage.l00;
import defpackage.v81;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class q72 implements rj0, el2, j00 {
    private static final gi0 r = gi0.b("proto");
    private final q92 m;
    private final p00 n;
    private final p00 o;
    private final sj0 p;
    private final ny1 q;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    interface b {
        Object apply(Object obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class c {
        final String a;
        final String b;

        private c(String str, String str2) {
            this.a = str;
            this.b = str2;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    interface d {
        Object a();
    }

    q72(p00 p00Var, p00 p00Var2, sj0 sj0Var, q92 q92Var, ny1 ny1Var) {
        this.m = q92Var;
        this.n = p00Var;
        this.o = p00Var2;
        this.p = sj0Var;
        this.q = ny1Var;
    }

    private byte[] A0(long j) {
        return (byte[]) E0(n0().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j)}, null, null, "sequence_num"), new b() { // from class: f72
            @Override // q72.b
            public final Object apply(Object obj) {
                return q72.I((Cursor) obj);
            }
        });
    }

    private Object B0(d dVar, b bVar) {
        long a2 = this.o.a();
        while (true) {
            try {
                return dVar.a();
            } catch (SQLiteDatabaseLockedException e) {
                if (this.o.a() >= this.p.b() + a2) {
                    return bVar.apply(e);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    private static gi0 C0(String str) {
        return str == null ? r : gi0.b(str);
    }

    private static String D0(Iterable iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(((xt1) it.next()).c());
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    static Object E0(Cursor cursor, b bVar) {
        try {
            return bVar.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    public static /* synthetic */ byte[] I(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (cursor.moveToNext()) {
            byte[] blob = cursor.getBlob(0);
            arrayList.add(blob);
            i += blob.length;
        }
        byte[] bArr = new byte[i];
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            byte[] bArr2 = (byte[]) arrayList.get(i3);
            System.arraycopy(bArr2, 0, bArr, i2, bArr2.length);
            i2 += bArr2.length;
        }
        return bArr;
    }

    public static /* synthetic */ List L(SQLiteDatabase sQLiteDatabase) {
        return (List) E0(sQLiteDatabase.rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]), new b() { // from class: n72
            @Override // q72.b
            public final Object apply(Object obj) {
                return q72.j((Cursor) obj);
            }
        });
    }

    public static /* synthetic */ l00 M(q72 q72Var, Map map, l00.a aVar, Cursor cursor) {
        q72Var.getClass();
        while (cursor.moveToNext()) {
            String string = cursor.getString(0);
            v81.b j0 = q72Var.j0(cursor.getInt(1));
            long j = cursor.getLong(2);
            if (!map.containsKey(string)) {
                map.put(string, new ArrayList());
            }
            ((List) map.get(string)).add(v81.c().c(j0).b(j).a());
        }
        q72Var.z0(aVar, map);
        aVar.e(q72Var.r0());
        aVar.d(q72Var.o0());
        aVar.c((String) q72Var.q.get());
        return aVar.b();
    }

    public static /* synthetic */ Long P(q72 q72Var, kj0 kj0Var, zr2 zr2Var, SQLiteDatabase sQLiteDatabase) {
        if (q72Var.u0()) {
            q72Var.d(1L, v81.b.CACHE_FULL, kj0Var.j());
            return -1L;
        }
        long l0 = q72Var.l0(sQLiteDatabase, zr2Var);
        int e = q72Var.p.e();
        byte[] a2 = kj0Var.e().a();
        boolean z = a2.length <= e;
        ContentValues contentValues = new ContentValues();
        contentValues.put("context_id", Long.valueOf(l0));
        contentValues.put("transport_name", kj0Var.j());
        contentValues.put("timestamp_ms", Long.valueOf(kj0Var.f()));
        contentValues.put("uptime_ms", Long.valueOf(kj0Var.k()));
        contentValues.put("payload_encoding", kj0Var.e().b().a());
        contentValues.put("code", kj0Var.d());
        contentValues.put("num_attempts", (Integer) 0);
        contentValues.put("inline", Boolean.valueOf(z));
        contentValues.put("payload", z ? a2 : new byte[0]);
        long insert = sQLiteDatabase.insert("events", null, contentValues);
        if (!z) {
            int ceil = (int) Math.ceil(a2.length / e);
            for (int i = 1; i <= ceil; i++) {
                byte[] copyOfRange = Arrays.copyOfRange(a2, (i - 1) * e, Math.min(i * e, a2.length));
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("event_id", Long.valueOf(insert));
                contentValues2.put("sequence_num", Integer.valueOf(i));
                contentValues2.put("bytes", copyOfRange);
                sQLiteDatabase.insert("event_payloads", null, contentValues2);
            }
        }
        for (Map.Entry entry : kj0Var.i().entrySet()) {
            ContentValues contentValues3 = new ContentValues();
            contentValues3.put("event_id", Long.valueOf(insert));
            contentValues3.put("name", (String) entry.getKey());
            contentValues3.put("value", (String) entry.getValue());
            sQLiteDatabase.insert("event_metadata", null, contentValues3);
        }
        return Long.valueOf(insert);
    }

    public static /* synthetic */ Object S(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.beginTransaction();
        return null;
    }

    public static /* synthetic */ Long V(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return null;
    }

    public static /* synthetic */ Object W(Throwable th) {
        throw new dl2("Timed out while trying to acquire the lock.", th);
    }

    public static /* synthetic */ Object X(String str, v81.b bVar, long j, SQLiteDatabase sQLiteDatabase) {
        if (((Boolean) E0(sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(bVar.a())}), new b() { // from class: z62
            @Override // q72.b
            public final Object apply(Object obj) {
                Boolean valueOf;
                valueOf = Boolean.valueOf(r0.getCount() > 0);
                return valueOf;
            }
        })).booleanValue()) {
            sQLiteDatabase.execSQL("UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + " + j + " WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(bVar.a())});
            return null;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("log_source", str);
        contentValues.put("reason", Integer.valueOf(bVar.a()));
        contentValues.put("events_dropped_count", Long.valueOf(j));
        sQLiteDatabase.insert("log_event_dropped", null, contentValues);
        return null;
    }

    public static /* synthetic */ Object a0(Map map, Cursor cursor) {
        while (true) {
            if (!cursor.moveToNext()) {
                return null;
            }
            long j = cursor.getLong(0);
            Set set = (Set) map.get(Long.valueOf(j));
            if (set == null) {
                set = new HashSet();
                map.put(Long.valueOf(j), set);
            }
            set.add(new c(cursor.getString(1), cursor.getString(2)));
        }
    }

    public static /* synthetic */ Integer b0(final q72 q72Var, long j, SQLiteDatabase sQLiteDatabase) {
        q72Var.getClass();
        String[] strArr = {String.valueOf(j)};
        E0(sQLiteDatabase.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr), new b() { // from class: u62
            @Override // q72.b
            public final Object apply(Object obj) {
                return q72.r(q72.this, (Cursor) obj);
            }
        });
        return Integer.valueOf(sQLiteDatabase.delete("events", "timestamp_ms < ?", strArr));
    }

    public static /* synthetic */ Object c0(q72 q72Var, List list, zr2 zr2Var, Cursor cursor) {
        q72Var.getClass();
        while (cursor.moveToNext()) {
            long j = cursor.getLong(0);
            boolean z = cursor.getInt(7) != 0;
            kj0.a k = kj0.a().j(cursor.getString(1)).i(cursor.getLong(2)).k(cursor.getLong(3));
            if (z) {
                k.h(new di0(C0(cursor.getString(4)), cursor.getBlob(5)));
            } else {
                k.h(new di0(C0(cursor.getString(4)), q72Var.A0(j)));
            }
            if (!cursor.isNull(6)) {
                k.g(Integer.valueOf(cursor.getInt(6)));
            }
            list.add(xt1.a(j, zr2Var, k.d()));
        }
        return null;
    }

    public static /* synthetic */ Object d0(q72 q72Var, SQLiteDatabase sQLiteDatabase) {
        q72Var.getClass();
        sQLiteDatabase.compileStatement("DELETE FROM log_event_dropped").execute();
        sQLiteDatabase.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + q72Var.n.a()).execute();
        return null;
    }

    public static /* synthetic */ tp2 e(long j, Cursor cursor) {
        cursor.moveToNext();
        return tp2.c().c(cursor.getLong(0)).b(j).a();
    }

    public static /* synthetic */ List g(q72 q72Var, zr2 zr2Var, SQLiteDatabase sQLiteDatabase) {
        List w0 = q72Var.w0(sQLiteDatabase, zr2Var, q72Var.p.d());
        for (ax1 ax1Var : ax1.values()) {
            if (ax1Var != zr2Var.d()) {
                int d2 = q72Var.p.d() - w0.size();
                if (d2 <= 0) {
                    break;
                }
                w0.addAll(q72Var.w0(sQLiteDatabase, zr2Var.f(ax1Var), d2));
            }
        }
        return q72Var.v0(w0, q72Var.x0(sQLiteDatabase, w0));
    }

    public static /* synthetic */ l00 g0(final q72 q72Var, String str, final Map map, final l00.a aVar, SQLiteDatabase sQLiteDatabase) {
        q72Var.getClass();
        return (l00) E0(sQLiteDatabase.rawQuery(str, new String[0]), new b() { // from class: e72
            @Override // q72.b
            public final Object apply(Object obj) {
                return q72.M(q72.this, map, aVar, (Cursor) obj);
            }
        });
    }

    public static /* synthetic */ Long h0(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return 0L;
    }

    public static /* synthetic */ tp2 i0(final long j, SQLiteDatabase sQLiteDatabase) {
        return (tp2) E0(sQLiteDatabase.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]), new b() { // from class: h72
            @Override // q72.b
            public final Object apply(Object obj) {
                return q72.e(j, (Cursor) obj);
            }
        });
    }

    public static /* synthetic */ List j(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            arrayList.add(zr2.a().b(cursor.getString(1)).d(cx1.b(cursor.getInt(2))).c(y0(cursor.getString(3))).a());
        }
        return arrayList;
    }

    private v81.b j0(int i) {
        v81.b bVar = v81.b.REASON_UNKNOWN;
        if (i == bVar.a()) {
            return bVar;
        }
        v81.b bVar2 = v81.b.MESSAGE_TOO_OLD;
        if (i == bVar2.a()) {
            return bVar2;
        }
        v81.b bVar3 = v81.b.CACHE_FULL;
        if (i == bVar3.a()) {
            return bVar3;
        }
        v81.b bVar4 = v81.b.PAYLOAD_TOO_BIG;
        if (i == bVar4.a()) {
            return bVar4;
        }
        v81.b bVar5 = v81.b.MAX_RETRIES_REACHED;
        if (i == bVar5.a()) {
            return bVar5;
        }
        v81.b bVar6 = v81.b.INVALID_PAYLOD;
        if (i == bVar6.a()) {
            return bVar6;
        }
        v81.b bVar7 = v81.b.SERVER_ERROR;
        if (i == bVar7.a()) {
            return bVar7;
        }
        h91.b("SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN", Integer.valueOf(i));
        return bVar;
    }

    private void k0(final SQLiteDatabase sQLiteDatabase) {
        B0(new d() { // from class: p62
            @Override // q72.d
            public final Object a() {
                return q72.S(sQLiteDatabase);
            }
        }, new b() { // from class: a72
            @Override // q72.b
            public final Object apply(Object obj) {
                return q72.W((Throwable) obj);
            }
        });
    }

    private long l0(SQLiteDatabase sQLiteDatabase, zr2 zr2Var) {
        Long s0 = s0(sQLiteDatabase, zr2Var);
        if (s0 != null) {
            return s0.longValue();
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("backend_name", zr2Var.b());
        contentValues.put("priority", Integer.valueOf(cx1.a(zr2Var.d())));
        contentValues.put("next_request_ms", (Integer) 0);
        if (zr2Var.c() != null) {
            contentValues.put("extras", Base64.encodeToString(zr2Var.c(), 0));
        }
        return sQLiteDatabase.insert("transport_contexts", null, contentValues);
    }

    public static /* synthetic */ Object n(q72 q72Var, Cursor cursor) {
        q72Var.getClass();
        while (cursor.moveToNext()) {
            q72Var.d(cursor.getInt(0), v81.b.MAX_RETRIES_REACHED, cursor.getString(1));
        }
        return null;
    }

    private it0 o0() {
        return it0.b().b(li2.c().b(m0()).c(sj0.a.f()).a()).a();
    }

    private long p0() {
        return n0().compileStatement("PRAGMA page_count").simpleQueryForLong();
    }

    public static /* synthetic */ SQLiteDatabase q(Throwable th) {
        throw new dl2("Timed out while trying to open db.", th);
    }

    private long q0() {
        return n0().compileStatement("PRAGMA page_size").simpleQueryForLong();
    }

    public static /* synthetic */ Object r(q72 q72Var, Cursor cursor) {
        q72Var.getClass();
        while (cursor.moveToNext()) {
            q72Var.d(cursor.getInt(0), v81.b.MESSAGE_TOO_OLD, cursor.getString(1));
        }
        return null;
    }

    private tp2 r0() {
        final long a2 = this.n.a();
        return (tp2) t0(new b() { // from class: g72
            @Override // q72.b
            public final Object apply(Object obj) {
                return q72.i0(a2, (SQLiteDatabase) obj);
            }
        });
    }

    public static /* synthetic */ Object s(final q72 q72Var, String str, String str2, SQLiteDatabase sQLiteDatabase) {
        q72Var.getClass();
        sQLiteDatabase.compileStatement(str).execute();
        E0(sQLiteDatabase.rawQuery(str2, null), new b() { // from class: x62
            @Override // q72.b
            public final Object apply(Object obj) {
                return q72.n(q72.this, (Cursor) obj);
            }
        });
        sQLiteDatabase.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
        return null;
    }

    private Long s0(SQLiteDatabase sQLiteDatabase, zr2 zr2Var) {
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(zr2Var.b(), String.valueOf(cx1.a(zr2Var.d()))));
        if (zr2Var.c() != null) {
            sb.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(zr2Var.c(), 0));
        } else {
            sb.append(" and extras is null");
        }
        return (Long) E0(sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null), new b() { // from class: c72
            @Override // q72.b
            public final Object apply(Object obj) {
                return q72.V((Cursor) obj);
            }
        });
    }

    private boolean u0() {
        return p0() * q0() >= this.p.f();
    }

    public static /* synthetic */ Boolean v(q72 q72Var, zr2 zr2Var, SQLiteDatabase sQLiteDatabase) {
        Long s0 = q72Var.s0(sQLiteDatabase, zr2Var);
        return s0 == null ? Boolean.FALSE : (Boolean) E0(q72Var.n0().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{s0.toString()}), new b() { // from class: w62
            @Override // q72.b
            public final Object apply(Object obj) {
                return Boolean.valueOf(((Cursor) obj).moveToNext());
            }
        });
    }

    private List v0(List list, Map map) {
        ListIterator listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            xt1 xt1Var = (xt1) listIterator.next();
            if (map.containsKey(Long.valueOf(xt1Var.c()))) {
                kj0.a l = xt1Var.b().l();
                for (c cVar : (Set) map.get(Long.valueOf(xt1Var.c()))) {
                    l.c(cVar.a, cVar.b);
                }
                listIterator.set(xt1.a(xt1Var.c(), xt1Var.d(), l.d()));
            }
        }
        return list;
    }

    private List w0(SQLiteDatabase sQLiteDatabase, final zr2 zr2Var, int i) {
        final ArrayList arrayList = new ArrayList();
        Long s0 = s0(sQLiteDatabase, zr2Var);
        if (s0 == null) {
            return arrayList;
        }
        E0(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline"}, "context_id = ?", new String[]{s0.toString()}, null, null, null, String.valueOf(i)), new b() { // from class: y62
            @Override // q72.b
            public final Object apply(Object obj) {
                return q72.c0(q72.this, arrayList, zr2Var, (Cursor) obj);
            }
        });
        return arrayList;
    }

    public static /* synthetic */ Object x(long j, zr2 zr2Var, SQLiteDatabase sQLiteDatabase) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(j));
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{zr2Var.b(), String.valueOf(cx1.a(zr2Var.d()))}) < 1) {
            contentValues.put("backend_name", zr2Var.b());
            contentValues.put("priority", Integer.valueOf(cx1.a(zr2Var.d())));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    private Map x0(SQLiteDatabase sQLiteDatabase, List list) {
        final HashMap hashMap = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i = 0; i < list.size(); i++) {
            sb.append(((xt1) list.get(i)).c());
            if (i < list.size() - 1) {
                sb.append(',');
            }
        }
        sb.append(')');
        E0(sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb.toString(), null, null, null, null), new b() { // from class: b72
            @Override // q72.b
            public final Object apply(Object obj) {
                return q72.a0(hashMap, (Cursor) obj);
            }
        });
        return hashMap;
    }

    private static byte[] y0(String str) {
        if (str == null) {
            return null;
        }
        return Base64.decode(str, 0);
    }

    private void z0(l00.a aVar, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            aVar.a(c91.c().c((String) entry.getKey()).b((List) entry.getValue()).a());
        }
    }

    @Override // defpackage.rj0
    public xt1 Q(final zr2 zr2Var, final kj0 kj0Var) {
        h91.c("SQLiteEventStore", "Storing event with priority=%s, name=%s for destination %s", zr2Var.d(), kj0Var.j(), zr2Var.b());
        long longValue = ((Long) t0(new b() { // from class: d72
            @Override // q72.b
            public final Object apply(Object obj) {
                return q72.P(q72.this, kj0Var, zr2Var, (SQLiteDatabase) obj);
            }
        })).longValue();
        if (longValue < 1) {
            return null;
        }
        return xt1.a(longValue, zr2Var, kj0Var);
    }

    @Override // defpackage.rj0
    public boolean R(final zr2 zr2Var) {
        return ((Boolean) t0(new b() { // from class: q62
            @Override // q72.b
            public final Object apply(Object obj) {
                return q72.v(q72.this, zr2Var, (SQLiteDatabase) obj);
            }
        })).booleanValue();
    }

    @Override // defpackage.rj0
    public void Z(final zr2 zr2Var, final long j) {
        t0(new b() { // from class: r62
            @Override // q72.b
            public final Object apply(Object obj) {
                return q72.x(j, zr2Var, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // defpackage.j00
    public void a() {
        t0(new b() { // from class: s62
            @Override // q72.b
            public final Object apply(Object obj) {
                return q72.d0(q72.this, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // defpackage.j00
    public l00 b() {
        final l00.a e = l00.e();
        final HashMap hashMap = new HashMap();
        final String str = "SELECT log_source, reason, events_dropped_count FROM log_event_dropped";
        return (l00) t0(new b() { // from class: v62
            @Override // q72.b
            public final Object apply(Object obj) {
                return q72.g0(q72.this, str, hashMap, e, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // defpackage.el2
    public Object c(el2.a aVar) {
        SQLiteDatabase n0 = n0();
        k0(n0);
        try {
            Object a2 = aVar.a();
            n0.setTransactionSuccessful();
            return a2;
        } finally {
            n0.endTransaction();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.m.close();
    }

    @Override // defpackage.j00
    public void d(final long j, final v81.b bVar, final String str) {
        t0(new b() { // from class: t62
            @Override // q72.b
            public final Object apply(Object obj) {
                return q72.X(str, bVar, j, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // defpackage.rj0
    public void e0(Iterable iterable) {
        if (iterable.iterator().hasNext()) {
            final String str = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + D0(iterable);
            final String str2 = "SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name";
            t0(new b() { // from class: o72
                @Override // q72.b
                public final Object apply(Object obj) {
                    return q72.s(q72.this, str, str2, (SQLiteDatabase) obj);
                }
            });
        }
    }

    @Override // defpackage.rj0
    public int h() {
        final long a2 = this.n.a() - this.p.c();
        return ((Integer) t0(new b() { // from class: m72
            @Override // q72.b
            public final Object apply(Object obj) {
                return q72.b0(q72.this, a2, (SQLiteDatabase) obj);
            }
        })).intValue();
    }

    @Override // defpackage.rj0
    public void k(Iterable iterable) {
        if (iterable.iterator().hasNext()) {
            n0().compileStatement("DELETE FROM events WHERE _id in " + D0(iterable)).execute();
        }
    }

    @Override // defpackage.rj0
    public Iterable m(final zr2 zr2Var) {
        return (Iterable) t0(new b() { // from class: p72
            @Override // q72.b
            public final Object apply(Object obj) {
                return q72.g(q72.this, zr2Var, (SQLiteDatabase) obj);
            }
        });
    }

    long m0() {
        return p0() * q0();
    }

    SQLiteDatabase n0() {
        final q92 q92Var = this.m;
        Objects.requireNonNull(q92Var);
        return (SQLiteDatabase) B0(new d() { // from class: i72
            @Override // q72.d
            public final Object a() {
                return q92.this.getWritableDatabase();
            }
        }, new b() { // from class: j72
            @Override // q72.b
            public final Object apply(Object obj) {
                return q72.q((Throwable) obj);
            }
        });
    }

    Object t0(b bVar) {
        SQLiteDatabase n0 = n0();
        n0.beginTransaction();
        try {
            Object apply = bVar.apply(n0);
            n0.setTransactionSuccessful();
            return apply;
        } finally {
            n0.endTransaction();
        }
    }

    @Override // defpackage.rj0
    public Iterable y() {
        return (Iterable) t0(new b() { // from class: k72
            @Override // q72.b
            public final Object apply(Object obj) {
                return q72.L((SQLiteDatabase) obj);
            }
        });
    }

    @Override // defpackage.rj0
    public long z(zr2 zr2Var) {
        return ((Long) E0(n0().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{zr2Var.b(), String.valueOf(cx1.a(zr2Var.d()))}), new b() { // from class: l72
            @Override // q72.b
            public final Object apply(Object obj) {
                return q72.h0((Cursor) obj);
            }
        })).longValue();
    }
}
