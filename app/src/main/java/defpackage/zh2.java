package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import defpackage.e10;
import defpackage.gx2;
import defpackage.xd1;
import defpackage.xl0;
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

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class zh2 implements em0, gx2, c10 {
    private static final tk0 r = tk0.b("proto");
    private final kk2 m;
    private final i10 n;
    private final i10 o;
    private final fm0 p;
    private final y72 q;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    interface b {
        Object apply(Object obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class c {
        final String a;
        final String b;

        private c(String str, String str2) {
            this.a = str;
            this.b = str2;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    interface d {
        Object a();
    }

    zh2(i10 i10Var, i10 i10Var2, fm0 fm0Var, kk2 kk2Var, y72 y72Var) {
        this.m = kk2Var;
        this.n = i10Var;
        this.o = i10Var2;
        this.p = fm0Var;
        this.q = y72Var;
    }

    public static /* synthetic */ Object A(long j, p43 p43Var, SQLiteDatabase sQLiteDatabase) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(j));
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{p43Var.b(), String.valueOf(g62.a(p43Var.d()))}) < 1) {
            contentValues.put("backend_name", p43Var.b());
            contentValues.put("priority", Integer.valueOf(g62.a(p43Var.d())));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    private List A0(List list, Map map) {
        ListIterator listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            d22 d22Var = (d22) listIterator.next();
            if (map.containsKey(Long.valueOf(d22Var.c()))) {
                xl0.a l = d22Var.b().l();
                for (c cVar : (Set) map.get(Long.valueOf(d22Var.c()))) {
                    l.c(cVar.a, cVar.b);
                }
                listIterator.set(d22.a(d22Var.c(), d22Var.d(), l.d()));
            }
        }
        return list;
    }

    public static /* synthetic */ byte[] B(Cursor cursor) {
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

    private List B0(SQLiteDatabase sQLiteDatabase, final p43 p43Var, int i) {
        final ArrayList arrayList = new ArrayList();
        Long x0 = x0(sQLiteDatabase, p43Var);
        if (x0 == null) {
            return arrayList;
        }
        J0(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline"}, "context_id = ?", new String[]{x0.toString()}, null, null, null, String.valueOf(i)), new b() { // from class: hh2
            @Override // zh2.b
            public final Object apply(Object obj) {
                return zh2.g0(zh2.this, arrayList, p43Var, (Cursor) obj);
            }
        });
        return arrayList;
    }

    private Map C0(SQLiteDatabase sQLiteDatabase, List list) {
        final HashMap hashMap = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i = 0; i < list.size(); i++) {
            sb.append(((d22) list.get(i)).c());
            if (i < list.size() - 1) {
                sb.append(',');
            }
        }
        sb.append(')');
        J0(sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb.toString(), null, null, null, null), new b() { // from class: kh2
            @Override // zh2.b
            public final Object apply(Object obj) {
                return zh2.c0(hashMap, (Cursor) obj);
            }
        });
        return hashMap;
    }

    private static byte[] D0(String str) {
        if (str == null) {
            return null;
        }
        return Base64.decode(str, 0);
    }

    public static /* synthetic */ List E(SQLiteDatabase sQLiteDatabase) {
        return (List) J0(sQLiteDatabase.rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]), new b() { // from class: wh2
            @Override // zh2.b
            public final Object apply(Object obj) {
                return zh2.q((Cursor) obj);
            }
        });
    }

    private void E0(e10.a aVar, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            aVar.a(ee1.c().c((String) entry.getKey()).b((List) entry.getValue()).a());
        }
    }

    private byte[] F0(long j) {
        return (byte[]) J0(s0().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j)}, null, null, "sequence_num"), new b() { // from class: oh2
            @Override // zh2.b
            public final Object apply(Object obj) {
                return zh2.B((Cursor) obj);
            }
        });
    }

    private Object G0(d dVar, b bVar) {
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

    private static tk0 H0(String str) {
        return str == null ? r : tk0.b(str);
    }

    private static String I0(Iterable iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(((d22) it.next()).c());
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    static Object J0(Cursor cursor, b bVar) {
        try {
            return bVar.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    public static /* synthetic */ e10 R(zh2 zh2Var, Map map, e10.a aVar, Cursor cursor) {
        zh2Var.getClass();
        while (cursor.moveToNext()) {
            String string = cursor.getString(0);
            xd1.b o0 = zh2Var.o0(cursor.getInt(1));
            long j = cursor.getLong(2);
            if (!map.containsKey(string)) {
                map.put(string, new ArrayList());
            }
            ((List) map.get(string)).add(xd1.c().c(o0).b(j).a());
        }
        zh2Var.E0(aVar, map);
        aVar.e(zh2Var.w0());
        aVar.d(zh2Var.t0());
        aVar.c((String) zh2Var.q.get());
        return aVar.b();
    }

    public static /* synthetic */ Long T(zh2 zh2Var, xl0 xl0Var, p43 p43Var, SQLiteDatabase sQLiteDatabase) {
        if (zh2Var.z0()) {
            zh2Var.g(1L, xd1.b.CACHE_FULL, xl0Var.j());
            return -1L;
        }
        long q0 = zh2Var.q0(sQLiteDatabase, p43Var);
        int e = zh2Var.p.e();
        byte[] a2 = xl0Var.e().a();
        boolean z = a2.length <= e;
        ContentValues contentValues = new ContentValues();
        contentValues.put("context_id", Long.valueOf(q0));
        contentValues.put("transport_name", xl0Var.j());
        contentValues.put("timestamp_ms", Long.valueOf(xl0Var.f()));
        contentValues.put("uptime_ms", Long.valueOf(xl0Var.k()));
        contentValues.put("payload_encoding", xl0Var.e().b().a());
        contentValues.put("code", xl0Var.d());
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
        for (Map.Entry entry : xl0Var.i().entrySet()) {
            ContentValues contentValues3 = new ContentValues();
            contentValues3.put("event_id", Long.valueOf(insert));
            contentValues3.put("name", (String) entry.getKey());
            contentValues3.put("value", (String) entry.getValue());
            sQLiteDatabase.insert("event_metadata", null, contentValues3);
        }
        return Long.valueOf(insert);
    }

    public static /* synthetic */ Object U(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.beginTransaction();
        return null;
    }

    public static /* synthetic */ Long V(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return null;
    }

    public static /* synthetic */ Object Y(Throwable th) {
        throw new fx2("Timed out while trying to acquire the lock.", th);
    }

    public static /* synthetic */ Object b0(String str, xd1.b bVar, long j, SQLiteDatabase sQLiteDatabase) {
        if (((Boolean) J0(sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(bVar.a())}), new b() { // from class: ih2
            @Override // zh2.b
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

    public static /* synthetic */ Object c0(Map map, Cursor cursor) {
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

    public static /* synthetic */ Integer d0(final zh2 zh2Var, long j, SQLiteDatabase sQLiteDatabase) {
        zh2Var.getClass();
        String[] strArr = {String.valueOf(j)};
        J0(sQLiteDatabase.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr), new b() { // from class: dh2
            @Override // zh2.b
            public final Object apply(Object obj) {
                return zh2.v(zh2.this, (Cursor) obj);
            }
        });
        return Integer.valueOf(sQLiteDatabase.delete("events", "timestamp_ms < ?", strArr));
    }

    public static /* synthetic */ Object g0(zh2 zh2Var, List list, p43 p43Var, Cursor cursor) {
        zh2Var.getClass();
        while (cursor.moveToNext()) {
            long j = cursor.getLong(0);
            boolean z = cursor.getInt(7) != 0;
            xl0.a k = xl0.a().j(cursor.getString(1)).i(cursor.getLong(2)).k(cursor.getLong(3));
            if (z) {
                k.h(new qk0(H0(cursor.getString(4)), cursor.getBlob(5)));
            } else {
                k.h(new qk0(H0(cursor.getString(4)), zh2Var.F0(j)));
            }
            if (!cursor.isNull(6)) {
                k.g(Integer.valueOf(cursor.getInt(6)));
            }
            list.add(d22.a(j, p43Var, k.d()));
        }
        return null;
    }

    public static /* synthetic */ Object h0(zh2 zh2Var, SQLiteDatabase sQLiteDatabase) {
        zh2Var.getClass();
        sQLiteDatabase.compileStatement("DELETE FROM log_event_dropped").execute();
        sQLiteDatabase.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + zh2Var.n.a()).execute();
        return null;
    }

    public static /* synthetic */ e10 i0(final zh2 zh2Var, String str, final Map map, final e10.a aVar, SQLiteDatabase sQLiteDatabase) {
        zh2Var.getClass();
        return (e10) J0(sQLiteDatabase.rawQuery(str, new String[0]), new b() { // from class: nh2
            @Override // zh2.b
            public final Object apply(Object obj) {
                return zh2.R(zh2.this, map, aVar, (Cursor) obj);
            }
        });
    }

    public static /* synthetic */ d23 j(long j, Cursor cursor) {
        cursor.moveToNext();
        return d23.c().c(cursor.getLong(0)).b(j).a();
    }

    public static /* synthetic */ List l(zh2 zh2Var, p43 p43Var, SQLiteDatabase sQLiteDatabase) {
        List B0 = zh2Var.B0(sQLiteDatabase, p43Var, zh2Var.p.d());
        for (e62 e62Var : e62.values()) {
            if (e62Var != p43Var.d()) {
                int d2 = zh2Var.p.d() - B0.size();
                if (d2 <= 0) {
                    break;
                }
                B0.addAll(zh2Var.B0(sQLiteDatabase, p43Var.f(e62Var), d2));
            }
        }
        return zh2Var.A0(B0, zh2Var.C0(sQLiteDatabase, B0));
    }

    public static /* synthetic */ Long m0(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return 0L;
    }

    public static /* synthetic */ d23 n0(final long j, SQLiteDatabase sQLiteDatabase) {
        return (d23) J0(sQLiteDatabase.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]), new b() { // from class: qh2
            @Override // zh2.b
            public final Object apply(Object obj) {
                return zh2.j(j, (Cursor) obj);
            }
        });
    }

    private xd1.b o0(int i) {
        xd1.b bVar = xd1.b.REASON_UNKNOWN;
        if (i == bVar.a()) {
            return bVar;
        }
        xd1.b bVar2 = xd1.b.MESSAGE_TOO_OLD;
        if (i == bVar2.a()) {
            return bVar2;
        }
        xd1.b bVar3 = xd1.b.CACHE_FULL;
        if (i == bVar3.a()) {
            return bVar3;
        }
        xd1.b bVar4 = xd1.b.PAYLOAD_TOO_BIG;
        if (i == bVar4.a()) {
            return bVar4;
        }
        xd1.b bVar5 = xd1.b.MAX_RETRIES_REACHED;
        if (i == bVar5.a()) {
            return bVar5;
        }
        xd1.b bVar6 = xd1.b.INVALID_PAYLOD;
        if (i == bVar6.a()) {
            return bVar6;
        }
        xd1.b bVar7 = xd1.b.SERVER_ERROR;
        if (i == bVar7.a()) {
            return bVar7;
        }
        je1.b("SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN", Integer.valueOf(i));
        return bVar;
    }

    private void p0(final SQLiteDatabase sQLiteDatabase) {
        G0(new d() { // from class: yg2
            @Override // zh2.d
            public final Object a() {
                return zh2.U(sQLiteDatabase);
            }
        }, new b() { // from class: jh2
            @Override // zh2.b
            public final Object apply(Object obj) {
                return zh2.Y((Throwable) obj);
            }
        });
    }

    public static /* synthetic */ List q(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            arrayList.add(p43.a().b(cursor.getString(1)).d(g62.b(cursor.getInt(2))).c(D0(cursor.getString(3))).a());
        }
        return arrayList;
    }

    private long q0(SQLiteDatabase sQLiteDatabase, p43 p43Var) {
        Long x0 = x0(sQLiteDatabase, p43Var);
        if (x0 != null) {
            return x0.longValue();
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("backend_name", p43Var.b());
        contentValues.put("priority", Integer.valueOf(g62.a(p43Var.d())));
        contentValues.put("next_request_ms", (Integer) 0);
        if (p43Var.c() != null) {
            contentValues.put("extras", Base64.encodeToString(p43Var.c(), 0));
        }
        return sQLiteDatabase.insert("transport_contexts", null, contentValues);
    }

    public static /* synthetic */ Object t(zh2 zh2Var, Cursor cursor) {
        zh2Var.getClass();
        while (cursor.moveToNext()) {
            zh2Var.g(cursor.getInt(0), xd1.b.MAX_RETRIES_REACHED, cursor.getString(1));
        }
        return null;
    }

    private mx0 t0() {
        return mx0.b().b(iu2.c().b(r0()).c(fm0.a.f()).a()).a();
    }

    public static /* synthetic */ SQLiteDatabase u(Throwable th) {
        throw new fx2("Timed out while trying to open db.", th);
    }

    private long u0() {
        return s0().compileStatement("PRAGMA page_count").simpleQueryForLong();
    }

    public static /* synthetic */ Object v(zh2 zh2Var, Cursor cursor) {
        zh2Var.getClass();
        while (cursor.moveToNext()) {
            zh2Var.g(cursor.getInt(0), xd1.b.MESSAGE_TOO_OLD, cursor.getString(1));
        }
        return null;
    }

    private long v0() {
        return s0().compileStatement("PRAGMA page_size").simpleQueryForLong();
    }

    public static /* synthetic */ Object w(final zh2 zh2Var, String str, String str2, SQLiteDatabase sQLiteDatabase) {
        zh2Var.getClass();
        sQLiteDatabase.compileStatement(str).execute();
        J0(sQLiteDatabase.rawQuery(str2, null), new b() { // from class: gh2
            @Override // zh2.b
            public final Object apply(Object obj) {
                return zh2.t(zh2.this, (Cursor) obj);
            }
        });
        sQLiteDatabase.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
        return null;
    }

    private d23 w0() {
        final long a2 = this.n.a();
        return (d23) y0(new b() { // from class: ph2
            @Override // zh2.b
            public final Object apply(Object obj) {
                return zh2.n0(a2, (SQLiteDatabase) obj);
            }
        });
    }

    public static /* synthetic */ Boolean x(zh2 zh2Var, p43 p43Var, SQLiteDatabase sQLiteDatabase) {
        Long x0 = zh2Var.x0(sQLiteDatabase, p43Var);
        return x0 == null ? Boolean.FALSE : (Boolean) J0(zh2Var.s0().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{x0.toString()}), new b() { // from class: fh2
            @Override // zh2.b
            public final Object apply(Object obj) {
                return Boolean.valueOf(((Cursor) obj).moveToNext());
            }
        });
    }

    private Long x0(SQLiteDatabase sQLiteDatabase, p43 p43Var) {
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(p43Var.b(), String.valueOf(g62.a(p43Var.d()))));
        if (p43Var.c() != null) {
            sb.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(p43Var.c(), 0));
        } else {
            sb.append(" and extras is null");
        }
        return (Long) J0(sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null), new b() { // from class: lh2
            @Override // zh2.b
            public final Object apply(Object obj) {
                return zh2.V((Cursor) obj);
            }
        });
    }

    private boolean z0() {
        return u0() * v0() >= this.p.f();
    }

    @Override // defpackage.em0
    public Iterable G() {
        return (Iterable) y0(new b() { // from class: th2
            @Override // zh2.b
            public final Object apply(Object obj) {
                return zh2.E((SQLiteDatabase) obj);
            }
        });
    }

    @Override // defpackage.em0
    public long H(p43 p43Var) {
        return ((Long) J0(s0().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{p43Var.b(), String.valueOf(g62.a(p43Var.d()))}), new b() { // from class: uh2
            @Override // zh2.b
            public final Object apply(Object obj) {
                return zh2.m0((Cursor) obj);
            }
        })).longValue();
    }

    @Override // defpackage.em0
    public d22 W(final p43 p43Var, final xl0 xl0Var) {
        je1.c("SQLiteEventStore", "Storing event with priority=%s, name=%s for destination %s", p43Var.d(), xl0Var.j(), p43Var.b());
        long longValue = ((Long) y0(new b() { // from class: mh2
            @Override // zh2.b
            public final Object apply(Object obj) {
                return zh2.T(zh2.this, xl0Var, p43Var, (SQLiteDatabase) obj);
            }
        })).longValue();
        if (longValue < 1) {
            return null;
        }
        return d22.a(longValue, p43Var, xl0Var);
    }

    @Override // defpackage.em0
    public boolean X(final p43 p43Var) {
        return ((Boolean) y0(new b() { // from class: zg2
            @Override // zh2.b
            public final Object apply(Object obj) {
                return zh2.x(zh2.this, p43Var, (SQLiteDatabase) obj);
            }
        })).booleanValue();
    }

    @Override // defpackage.c10
    public void b() {
        y0(new b() { // from class: bh2
            @Override // zh2.b
            public final Object apply(Object obj) {
                return zh2.h0(zh2.this, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // defpackage.c10
    public e10 c() {
        final e10.a e = e10.e();
        final HashMap hashMap = new HashMap();
        final String str = "SELECT log_source, reason, events_dropped_count FROM log_event_dropped";
        return (e10) y0(new b() { // from class: eh2
            @Override // zh2.b
            public final Object apply(Object obj) {
                return zh2.i0(zh2.this, str, hashMap, e, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.m.close();
    }

    @Override // defpackage.gx2
    public Object e(gx2.a aVar) {
        SQLiteDatabase s0 = s0();
        p0(s0);
        try {
            Object h = aVar.h();
            s0.setTransactionSuccessful();
            return h;
        } finally {
            s0.endTransaction();
        }
    }

    @Override // defpackage.em0
    public void f0(final p43 p43Var, final long j) {
        y0(new b() { // from class: ah2
            @Override // zh2.b
            public final Object apply(Object obj) {
                return zh2.A(j, p43Var, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // defpackage.c10
    public void g(final long j, final xd1.b bVar, final String str) {
        y0(new b() { // from class: ch2
            @Override // zh2.b
            public final Object apply(Object obj) {
                return zh2.b0(str, bVar, j, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // defpackage.em0
    public void j0(Iterable iterable) {
        if (iterable.iterator().hasNext()) {
            final String str = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + I0(iterable);
            final String str2 = "SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name";
            y0(new b() { // from class: xh2
                @Override // zh2.b
                public final Object apply(Object obj) {
                    return zh2.w(zh2.this, str, str2, (SQLiteDatabase) obj);
                }
            });
        }
    }

    @Override // defpackage.em0
    public int k() {
        final long a2 = this.n.a() - this.p.c();
        return ((Integer) y0(new b() { // from class: vh2
            @Override // zh2.b
            public final Object apply(Object obj) {
                return zh2.d0(zh2.this, a2, (SQLiteDatabase) obj);
            }
        })).intValue();
    }

    @Override // defpackage.em0
    public void n(Iterable iterable) {
        if (iterable.iterator().hasNext()) {
            s0().compileStatement("DELETE FROM events WHERE _id in " + I0(iterable)).execute();
        }
    }

    @Override // defpackage.em0
    public Iterable p(final p43 p43Var) {
        return (Iterable) y0(new b() { // from class: yh2
            @Override // zh2.b
            public final Object apply(Object obj) {
                return zh2.l(zh2.this, p43Var, (SQLiteDatabase) obj);
            }
        });
    }

    long r0() {
        return u0() * v0();
    }

    SQLiteDatabase s0() {
        final kk2 kk2Var = this.m;
        Objects.requireNonNull(kk2Var);
        return (SQLiteDatabase) G0(new d() { // from class: rh2
            @Override // zh2.d
            public final Object a() {
                return kk2.this.getWritableDatabase();
            }
        }, new b() { // from class: sh2
            @Override // zh2.b
            public final Object apply(Object obj) {
                return zh2.u((Throwable) obj);
            }
        });
    }

    Object y0(b bVar) {
        SQLiteDatabase s0 = s0();
        s0.beginTransaction();
        try {
            Object apply = bVar.apply(s0);
            s0.setTransactionSuccessful();
            return apply;
        } finally {
            s0.endTransaction();
        }
    }
}
