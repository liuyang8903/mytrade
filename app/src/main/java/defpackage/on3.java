package defpackage;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.StrictMode;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class on3 implements sn3 {
    private static final Map h = new c8();
    public static final String[] i = {"key", "value"};
    private final ContentResolver a;
    private final Uri b;
    private final Runnable c;
    private final ContentObserver d;
    private final Object e;
    private volatile Map f;
    private final List g;

    private on3(ContentResolver contentResolver, Uri uri, Runnable runnable) {
        nn3 nn3Var = new nn3(this, null);
        this.d = nn3Var;
        this.e = new Object();
        this.g = new ArrayList();
        contentResolver.getClass();
        uri.getClass();
        this.a = contentResolver;
        this.b = uri;
        this.c = runnable;
        contentResolver.registerContentObserver(uri, false, nn3Var);
    }

    public static on3 b(ContentResolver contentResolver, Uri uri, Runnable runnable) {
        on3 on3Var;
        synchronized (on3.class) {
            Map map = h;
            on3Var = (on3) map.get(uri);
            if (on3Var == null) {
                try {
                    on3 on3Var2 = new on3(contentResolver, uri, runnable);
                    try {
                        map.put(uri, on3Var2);
                    } catch (SecurityException unused) {
                    }
                    on3Var = on3Var2;
                } catch (SecurityException unused2) {
                }
            }
        }
        return on3Var;
    }

    static synchronized void e() {
        synchronized (on3.class) {
            try {
                for (on3 on3Var : h.values()) {
                    on3Var.a.unregisterContentObserver(on3Var.d);
                }
                h.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.sn3
    public final /* bridge */ /* synthetic */ Object a(String str) {
        return (String) c().get(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Map c() {
        Map map;
        Map map2;
        Map map3 = this.f;
        Map map4 = map3;
        if (map3 == null) {
            synchronized (this.e) {
                Map map5 = this.f;
                map = map5;
                if (map5 == null) {
                    StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
                    try {
                        try {
                            map2 = (Map) qn3.a(new rn3() { // from class: mn3
                                @Override // defpackage.rn3
                                public final Object a() {
                                    return on3.this.d();
                                }
                            });
                        } catch (SQLiteException | IllegalStateException | SecurityException unused) {
                            Log.e("ConfigurationContentLdr", "PhenotypeFlag unable to load ContentProvider, using default values");
                            StrictMode.setThreadPolicy(allowThreadDiskReads);
                            map2 = null;
                        }
                        this.f = map2;
                        allowThreadDiskReads = map2;
                        map = allowThreadDiskReads;
                    } finally {
                        StrictMode.setThreadPolicy(allowThreadDiskReads);
                    }
                }
            }
            map4 = map;
        }
        return map4 != null ? map4 : Collections.EMPTY_MAP;
    }

    final /* synthetic */ Map d() {
        Cursor query = this.a.query(this.b, i, null, null, null);
        if (query == null) {
            return Collections.EMPTY_MAP;
        }
        try {
            int count = query.getCount();
            if (count == 0) {
                return Collections.EMPTY_MAP;
            }
            Map c8Var = count <= 256 ? new c8(count) : new HashMap(count, 1.0f);
            while (query.moveToNext()) {
                c8Var.put(query.getString(0), query.getString(1));
            }
            return c8Var;
        } finally {
            query.close();
        }
    }

    public final void f() {
        synchronized (this.e) {
            this.f = null;
            this.c.run();
        }
        synchronized (this) {
            try {
                Iterator it = this.g.iterator();
                if (it.hasNext()) {
                    g03.a(it.next());
                    throw null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
