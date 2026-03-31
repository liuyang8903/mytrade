package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.util.Pair;
import android.widget.ImageView;
import defpackage.gc1;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Vector;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.terminal.Publisher;
import net.metaquotes.metatrader4.tools.Journal;
import net.metaquotes.metatrader4.tools.Settings;
import net.metaquotes.metatrader4.types.AccountRecord;
import net.metaquotes.metatrader4.types.ServerRecord;
import okio.Segment;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class vm1 {
    private static vm1 i;
    private static String r;
    private Thread c;
    private final wm1 d;
    private Runnable e;
    private final d82 h;
    private static final Object j = new Object();
    private static final Vector k = new Vector();
    private static final Vector l = new Vector();
    private static final Vector m = new Vector();
    private static final HashMap n = new HashMap();
    private static final HashSet o = new HashSet();
    private static final HashSet p = new HashSet();
    private static String q = null;
    private static final d82 s = new d();
    private Context a = null;
    private List b = null;
    private volatile boolean f = false;
    private final d82 g = new a();

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements d82 {
        a() {
        }

        @Override // defpackage.d82
        public void a(int i, int i2, Object obj) {
            vm1 w = vm1.w();
            if (w != null) {
                w.B(vm1.this.a);
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b implements d82 {
        b() {
        }

        @Override // defpackage.d82
        public void a(int i, int i2, Object obj) {
            synchronized (vm1.k) {
                vm1.k.notify();
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class c implements e.a {
        final /* synthetic */ String a;

        c(String str) {
            this.a = str;
        }

        @Override // vm1.e.a
        public void a() {
            synchronized (vm1.m) {
                vm1.p.remove(this.a);
                vm1.o.add(this.a);
            }
        }

        @Override // vm1.e.a
        public void b() {
            synchronized (vm1.m) {
                vm1.p.remove(this.a);
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class d implements d82 {
        d() {
        }

        @Override // defpackage.d82
        public void a(int i, int i2, Object obj) {
            net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
            if (r0 != null) {
                String v = vm1.v(r0);
                if (TextUtils.isEmpty(v) || v.equals("MetaQuotes-Demo")) {
                    return;
                }
                vm1.M(v);
                dm0.t(v);
                Publisher.unsubscribe(100, vm1.s);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class e extends z5 {
        private final String c;
        private final boolean d;
        private final a e;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        interface a {
            void a();

            void b();
        }

        public e(String str, boolean z, a aVar) {
            this.c = str;
            this.d = ml1.h() | z;
            this.e = aVar;
        }

        private void o(InputStream inputStream, int i) {
            if (inputStream == null || i != 200) {
                this.e.a();
                return;
            }
            StringBuilder i2 = eu2.i();
            if (TextUtils.isEmpty(this.c) || i2 == null) {
                this.e.a();
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(this.c);
            sb.append((ml1.h() || !this.d) ? "" : "_64");
            String sb2 = sb.toString();
            File file = new File(i2.toString(), sb2);
            try {
                synchronized (vm1.n) {
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        boolean p = p(inputStream, fileOutputStream);
                        fileOutputStream.close();
                        if (p) {
                            vm1.n.put(file.getAbsolutePath(), BitmapFactory.decodeFile(file.getAbsolutePath()));
                            Publisher.publish(32759);
                            Journal.debug("WhiteLabels: icon(%s)", sb2);
                        }
                    } finally {
                    }
                }
            } catch (FileNotFoundException unused) {
                Journal.add("WhiteLabels", "Can't create icon file: %s", file.getAbsolutePath());
            } catch (IOException e) {
                Journal.add("WhiteLabels", "I/O error with icon file: %s[%s]", file.getAbsolutePath(), e.getMessage());
            }
            this.e.b();
        }

        private boolean p(InputStream inputStream, FileOutputStream fileOutputStream) {
            if (inputStream != null && fileOutputStream != null) {
                byte[] bArr = new byte[Segment.SHARE_MINIMUM];
                while (true) {
                    try {
                        int read = inputStream.read(bArr);
                        if (read <= 0) {
                            return true;
                        }
                        fileOutputStream.write(bArr, 0, read);
                    } catch (IOException e) {
                        Journal.add("WhiteLabels", "I/O error while writing file: %s", e.getMessage());
                    }
                }
            }
            return false;
        }

        public boolean equals(Object obj) {
            if (obj instanceof e) {
                e eVar = (e) obj;
                if (TextUtils.equals(eVar.c, this.c) && this.d == eVar.d) {
                    return true;
                }
            }
            return false;
        }

        @Override // defpackage.z5
        public String f() {
            return "IconsLoader";
        }

        @Override // defpackage.z5
        public String g(e6 e6Var) {
            String str = this.c;
            StringBuilder sb = new StringBuilder();
            sb.append(String.format("%1$scdn/mobile/logos/", e6Var.f()));
            sb.append(str.charAt(0));
            sb.append('/');
            sb.append(str);
            sb.append(this.d ? "_64" : "");
            sb.append(".png");
            return sb.toString();
        }

        @Override // defpackage.z5
        public void i(InputStream inputStream, int i) {
            o(inputStream, i);
        }
    }

    private vm1(Context context) {
        b bVar = new b();
        this.h = bVar;
        this.d = new wm1();
        this.e = new Runnable() { // from class: um1
            @Override // java.lang.Runnable
            public final void run() {
                vm1.this.I();
            }
        };
        if (context == null) {
            Journal.add("Api", "initialization failed");
        }
        StringBuilder i2 = eu2.i();
        q = i2 != null ? i2.toString() : null;
        if (context != null) {
            B(context);
        }
        Publisher.subscribe(32766, bVar);
    }

    public static void A(Context context) {
        synchronized (j) {
            try {
                if (i == null) {
                    i = new vm1(context);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean B(Context context) {
        if (context == null) {
            return false;
        }
        this.a = context;
        if (!Publisher.hasHandler(1009, this.g)) {
            Publisher.subscribe(1009, this.g);
        }
        if (this.c == null) {
            Thread thread = new Thread(this.e);
            this.c = thread;
            thread.setName("Api");
            this.c.start();
        }
        C();
        return true;
    }

    private void C() {
        this.b = s();
    }

    public static Bitmap D(String str, boolean z) {
        String str2;
        if (TextUtils.isEmpty(str) || (str2 = q) == null) {
            return null;
        }
        String str3 = str2 + str;
        if (z && !ml1.h()) {
            str3 = str3 + "_64";
        }
        HashMap hashMap = n;
        synchronized (hashMap) {
            try {
                Bitmap bitmap = (Bitmap) hashMap.get(str3);
                if (bitmap != null) {
                    return bitmap;
                }
                if (new File(str3).exists()) {
                    bitmap = BitmapFactory.decodeFile(str3);
                }
                if (bitmap != null) {
                    hashMap.put(str3, bitmap);
                    return bitmap;
                }
                O(str, z);
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static Bitmap E(ServerRecord serverRecord, boolean z) {
        if (serverRecord != null) {
            return D(serverRecord.o, z);
        }
        return null;
    }

    public static boolean F(ImageView imageView, ServerRecord serverRecord, boolean z) {
        if (imageView == null || serverRecord == null) {
            return false;
        }
        Bitmap E = E(serverRecord, z);
        if (E != null) {
            imageView.setImageBitmap(E);
            return true;
        }
        imageView.setImageResource(R.drawable.ic_server_default);
        return true;
    }

    private void G(JSONArray jSONArray, List list) {
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            try {
                Object obj = jSONArray.get(i2);
                if (obj instanceof JSONObject) {
                    H((JSONObject) obj, list);
                } else if (obj instanceof JSONArray) {
                    G((JSONArray) obj, list);
                }
            } catch (JSONException unused) {
            }
        }
    }

    private void H(JSONObject jSONObject, List list) {
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            try {
                String next = keys.next();
                Object obj = jSONObject.get(next);
                if (obj instanceof JSONObject) {
                    H((JSONObject) obj, list);
                } else if (obj instanceof JSONArray) {
                    G((JSONArray) obj, list);
                } else {
                    String trim = obj.toString().trim();
                    if (trim.startsWith("http://")) {
                        trim = trim.substring(7);
                    } else if (trim.startsWith("https://")) {
                        trim = trim.substring(8);
                    }
                    while (true) {
                        if (!trim.startsWith("/") && !trim.startsWith(":")) {
                            break;
                        }
                        trim = trim.substring(1);
                    }
                    while (true) {
                        if (!trim.endsWith("/") && !trim.endsWith(":")) {
                            break;
                        }
                        trim = trim.substring(0, trim.length() - 1);
                    }
                    list.add(new Pair(next, trim));
                }
            } catch (JSONException unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I() {
        N();
    }

    private void J(e6 e6Var) {
        int i2 = 0;
        while (true) {
            Vector vector = l;
            if (i2 >= vector.size()) {
                return;
            }
            z5 z5Var = (z5) vector.get(i2);
            boolean c2 = z5Var.c(e6Var, new x80());
            boolean z = e6Var.d() != 0;
            if (c2 || !z || z5Var.n() || !z5Var.a()) {
                z5Var.l();
            } else {
                z(z5Var, e6Var);
                i2--;
                e6Var = this.d.i();
            }
            i2++;
        }
    }

    private void K() {
        long currentTimeMillis = System.currentTimeMillis();
        long d2 = Settings.d("Install.Time", -1L);
        if (d2 < 0) {
            Settings.p("Install.Time", currentTimeMillis);
            d2 = currentTimeMillis;
        }
        long j2 = (currentTimeMillis - d2) / 86400000;
        if (j2 >= 3 && !Settings.a("Retention.Day3", false)) {
            Settings.m("Retention.Day3", true);
        }
        if (j2 < 7 || Settings.a("Retention.Day7", false)) {
            return;
        }
        Settings.m("Retention.Day7", true);
    }

    public static void L(String str) {
        wm1.o(str);
        z5.m(str);
    }

    public static void M(String str) {
        r = str;
    }

    private void N() {
        this.f = true;
        K();
        while (this.f) {
            Vector vector = k;
            synchronized (vector) {
                if (vector.isEmpty()) {
                    this.d.c();
                    try {
                        vector.wait();
                    } catch (InterruptedException unused) {
                    }
                } else {
                    r();
                    e6 i2 = this.d.i();
                    if (i2 != null) {
                        J(i2);
                        l.clear();
                    }
                }
            }
        }
        Vector vector2 = k;
        synchronized (vector2) {
            o(l);
            o(vector2);
            o(m);
        }
    }

    public static void O(String str, boolean z) {
        synchronized (m) {
            try {
                HashSet hashSet = p;
                if (!hashSet.contains(str) && !o.contains(str)) {
                    hashSet.add(str);
                    e eVar = new e(str, z, new c(str));
                    int i2 = 0;
                    while (true) {
                        Vector vector = m;
                        if (i2 >= vector.size()) {
                            Vector vector2 = k;
                            synchronized (vector2) {
                                vector.add(eVar);
                                vector2.add(eVar);
                                vector2.notify();
                            }
                            return;
                        }
                        if (eVar.equals(vector.get(i2))) {
                            p.remove(str);
                            return;
                        }
                        i2++;
                    }
                }
            } finally {
            }
        }
    }

    public static /* synthetic */ boolean a(z5 z5Var) {
        return z5Var instanceof e;
    }

    public static /* synthetic */ boolean b(z5 z5Var) {
        return z5Var instanceof e;
    }

    public static void m() {
        Vector vector = k;
        synchronized (vector) {
            vector.notify();
        }
    }

    public static void n() {
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 != null && y52.e()) {
            String u = u(r0);
            if (u == null) {
                u = v(r0);
            }
            M(u);
        }
        if (y52.e()) {
            dm0.t(r);
        } else {
            q();
        }
        vm1 vm1Var = i;
        if (vm1Var != null) {
            vm1Var.C();
        }
    }

    private void o(Vector vector) {
        for (int i2 = 0; i2 < vector.size(); i2++) {
            ((z5) vector.get(i2)).l();
        }
        vector.clear();
    }

    private static void q() {
        d82 d82Var = s;
        if (Publisher.hasHandler(100, d82Var)) {
            return;
        }
        Publisher.subscribe(100, d82Var);
    }

    private void r() {
        Vector vector = k;
        synchronized (vector) {
            try {
                Vector vector2 = l;
                int size = vector2.size();
                vector2.setSize(vector.size() + size);
                int i2 = 0;
                while (true) {
                    Vector vector3 = l;
                    if (i2 < vector3.size()) {
                        vector3.set(i2 + size, (z5) k.get(i2));
                        i2++;
                    } else {
                        k.clear();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private List s() {
        String i2 = Settings.i("Preferential.AlAppLinkData", "");
        if (i2 == null || TextUtils.isEmpty(i2)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            H(new JSONObject(i2), arrayList);
            return arrayList;
        } catch (JSONException unused) {
            Journal.debug("Applink syntax error", new Object[0]);
            return arrayList;
        }
    }

    public static AccountRecord t() {
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        return r0.accountsGet(r0.h());
    }

    private static String u(net.metaquotes.metatrader4.terminal.a aVar) {
        AccountRecord accountRecord;
        LinkedList linkedList = new LinkedList();
        aVar.accountsGet(linkedList);
        if (linkedList.size() <= 0 || (accountRecord = linkedList.get(0)) == null) {
            return null;
        }
        return accountRecord.o;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String v(net.metaquotes.metatrader4.terminal.a aVar) {
        AccountRecord accountRecord;
        AccountRecord accountsGet;
        long d2 = Settings.d("Main.LastAccount", 0L);
        if (d2 > 0 && (accountsGet = aVar.accountsGet(d2)) != null && !TextUtils.isEmpty(accountsGet.o)) {
            return accountsGet.o;
        }
        LinkedList linkedList = new LinkedList();
        aVar.accountsGet(linkedList);
        if (!linkedList.isEmpty() && (accountRecord = linkedList.get(0)) != null && !TextUtils.isEmpty(accountRecord.o)) {
            return accountRecord.o;
        }
        List d3 = y52.d();
        if (d3 != null && !d3.isEmpty()) {
            Iterator it = d3.iterator();
            String str = null;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                String str2 = (String) it.next();
                if (!TextUtils.isEmpty(str2)) {
                    if (!"MetaQuotes-Demo".equals(str2)) {
                        str = str2;
                        break;
                    }
                    if (str == null) {
                        str = str2;
                    }
                }
            }
            if (str != null) {
                return str;
            }
        }
        return "MetaQuotes-Demo";
    }

    public static vm1 w() {
        return x(null);
    }

    public static vm1 x(Context context) {
        vm1 vm1Var;
        synchronized (j) {
            try {
                if (i == null) {
                    i = new vm1(context);
                }
                vm1Var = i;
            } catch (Throwable th) {
                throw th;
            }
        }
        return vm1Var;
    }

    private void z(z5 z5Var, e6 e6Var) {
        int incrementAndGet = z5Var.a.incrementAndGet();
        this.d.e(e6Var.d());
        Vector vector = k;
        synchronized (vector) {
            if (!tt1.c()) {
                try {
                    vector.wait(Math.min((1 << incrementAndGet) * 1000, 5000));
                } catch (InterruptedException unused) {
                }
            }
        }
    }

    public void p() {
        Vector vector = m;
        synchronized (vector) {
            p.clear();
            o.clear();
            Vector vector2 = k;
            synchronized (vector2) {
                gc1.a(vector, new gc1.a() { // from class: sm1
                    @Override // gc1.a
                    public final boolean a(Object obj) {
                        return vm1.a((z5) obj);
                    }
                });
                gc1.a(vector2, new gc1.a() { // from class: tm1
                    @Override // gc1.a
                    public final boolean a(Object obj) {
                        return vm1.b((z5) obj);
                    }
                });
            }
        }
    }

    public wm1 y() {
        return this.d;
    }
}
