package defpackage;

import android.content.Context;
import android.os.Build;
import defpackage.n52;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
class uz0 {
    private static final n52.a b = r52.f("fire-global");
    private static final n52.a c = r52.f("fire-count");
    private static final n52.a d = r52.g("last-used-date");
    private final h71 a;

    public uz0(Context context, String str) {
        this.a = new h71(context, "FirebaseHeartBeat" + str);
    }

    public static /* synthetic */ b83 a(long j, jo1 jo1Var) {
        jo1Var.i(b, Long.valueOf(j));
        return null;
    }

    public static /* synthetic */ b83 b(uz0 uz0Var, String str, String str2, n52.a aVar, jo1 jo1Var) {
        uz0Var.getClass();
        n52.a aVar2 = d;
        if (((String) i71.a(jo1Var, aVar2, "")).equals(str)) {
            n52.a i = uz0Var.i(jo1Var, str);
            if (i == null || i.a().equals(str2)) {
                return null;
            }
            uz0Var.q(jo1Var, aVar, str);
            return null;
        }
        n52.a aVar3 = c;
        long longValue = ((Long) i71.a(jo1Var, aVar3, 0L)).longValue();
        if (longValue + 1 == 30) {
            longValue = uz0Var.e(jo1Var);
        }
        HashSet hashSet = new HashSet((Collection) i71.a(jo1Var, aVar, new HashSet()));
        hashSet.add(str);
        jo1Var.i(aVar, hashSet);
        jo1Var.i(aVar3, Long.valueOf(longValue + 1));
        jo1Var.i(aVar2, str);
        return null;
    }

    public static /* synthetic */ b83 c(uz0 uz0Var, jo1 jo1Var) {
        Set a;
        uz0Var.getClass();
        long j = 0;
        for (Map.Entry entry : jo1Var.a().entrySet()) {
            if (entry.getValue() instanceof Set) {
                n52.a aVar = (n52.a) entry.getKey();
                Set set = (Set) entry.getValue();
                String h = uz0Var.h(System.currentTimeMillis());
                if (set.contains(h)) {
                    a = pz0.a(new Object[]{h});
                    jo1Var.i(aVar, a);
                    j++;
                } else {
                    jo1Var.h(aVar);
                }
            }
        }
        if (j == 0) {
            jo1Var.h(c);
            return null;
        }
        jo1Var.i(c, Long.valueOf(j));
        return null;
    }

    public static /* synthetic */ b83 d(uz0 uz0Var, String str, jo1 jo1Var) {
        uz0Var.getClass();
        jo1Var.i(d, str);
        uz0Var.l(jo1Var, str);
        return null;
    }

    private synchronized long e(jo1 jo1Var) {
        long j;
        try {
            long longValue = ((Long) i71.a(jo1Var, c, 0L)).longValue();
            String str = "";
            Set hashSet = new HashSet();
            String str2 = null;
            for (Map.Entry entry : jo1Var.a().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    Set<String> set = (Set) entry.getValue();
                    for (String str3 : set) {
                        if (str2 != null && str2.compareTo(str3) <= 0) {
                        }
                        str = ((n52.a) entry.getKey()).a();
                        hashSet = set;
                        str2 = str3;
                    }
                }
            }
            HashSet hashSet2 = new HashSet(hashSet);
            hashSet2.remove(str2);
            jo1Var.i(r52.h(str), hashSet2);
            j = longValue - 1;
            jo1Var.i(c, Long.valueOf(j));
        } catch (Throwable th) {
            throw th;
        }
        return j;
    }

    private synchronized String h(long j) {
        Instant instant;
        ZoneOffset zoneOffset;
        OffsetDateTime atOffset;
        LocalDateTime localDateTime;
        DateTimeFormatter dateTimeFormatter;
        String format;
        if (Build.VERSION.SDK_INT < 26) {
            return new SimpleDateFormat("yyyy-MM-dd", Locale.UK).format(new Date(j));
        }
        instant = new Date(j).toInstant();
        zoneOffset = ZoneOffset.UTC;
        atOffset = instant.atOffset(zoneOffset);
        localDateTime = atOffset.toLocalDateTime();
        dateTimeFormatter = DateTimeFormatter.ISO_LOCAL_DATE;
        format = localDateTime.format(dateTimeFormatter);
        return format;
    }

    private synchronized n52.a i(jo1 jo1Var, String str) {
        for (Map.Entry entry : jo1Var.a().entrySet()) {
            if (entry.getValue() instanceof Set) {
                Iterator it = ((Set) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (str.equals((String) it.next())) {
                        return r52.h(((n52.a) entry.getKey()).a());
                    }
                }
            }
        }
        return null;
    }

    private synchronized void l(jo1 jo1Var, String str) {
        try {
            n52.a i = i(jo1Var, str);
            if (i == null) {
                return;
            }
            HashSet hashSet = new HashSet((Collection) i71.a(jo1Var, i, new HashSet()));
            hashSet.remove(str);
            if (hashSet.isEmpty()) {
                jo1Var.h(i);
            } else {
                jo1Var.i(i, hashSet);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized void q(jo1 jo1Var, n52.a aVar, String str) {
        l(jo1Var, str);
        HashSet hashSet = new HashSet((Collection) i71.a(jo1Var, aVar, new HashSet()));
        hashSet.add(str);
        jo1Var.i(aVar, hashSet);
    }

    synchronized void f() {
        this.a.g(new nv0() { // from class: tz0
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                return uz0.c(uz0.this, (jo1) obj);
            }
        });
    }

    synchronized List g() {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            String h = h(System.currentTimeMillis());
            for (Map.Entry entry : this.a.h().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    HashSet hashSet = new HashSet((Set) entry.getValue());
                    hashSet.remove(h);
                    if (!hashSet.isEmpty()) {
                        arrayList.add(vz0.a(((n52.a) entry.getKey()).a(), new ArrayList(hashSet)));
                    }
                }
            }
            p(System.currentTimeMillis());
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    synchronized boolean j(long j, long j2) {
        return h(j).equals(h(j2));
    }

    synchronized void k() {
        final String h = h(System.currentTimeMillis());
        this.a.g(new nv0() { // from class: qz0
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                return uz0.d(uz0.this, h, (jo1) obj);
            }
        });
    }

    synchronized boolean m(long j) {
        return n(b, j);
    }

    synchronized boolean n(n52.a aVar, long j) {
        if (j(((Long) this.a.j(aVar, -1L)).longValue(), j)) {
            return false;
        }
        this.a.k(aVar, Long.valueOf(j));
        return true;
    }

    synchronized void o(long j, final String str) {
        final String h = h(j);
        final n52.a h2 = r52.h(str);
        this.a.g(new nv0() { // from class: sz0
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                return uz0.b(uz0.this, h, str, h2, (jo1) obj);
            }
        });
    }

    synchronized void p(final long j) {
        this.a.g(new nv0() { // from class: rz0
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                return uz0.a(j, (jo1) obj);
            }
        });
    }
}
