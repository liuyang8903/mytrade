package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.util.Pair;
import android.widget.ImageView;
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
import java.util.function.Predicate;
import net.metaquotes.metatrader4.MT4Application;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.terminal.Publisher;
import net.metaquotes.metatrader4.tools.Journal;
import net.metaquotes.metatrader4.tools.Settings;
import net.metaquotes.metatrader4.types.AccountRecord;
import net.metaquotes.metatrader4.types.ServerRecord;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ug1 {
    private static ug1 i;
    private static String r;
    private Thread c;
    private final vg1 d;
    private Runnable e;
    private final sy1 h;
    private static final Object j = new Object();
    private static final Vector k = new Vector();
    private static final Vector l = new Vector();
    private static final Vector m = new Vector();
    private static final HashMap n = new HashMap();
    private static final HashSet o = new HashSet();
    private static final HashSet p = new HashSet();
    private static String q = null;
    private static final sy1 s = new e();
    private Context a = null;
    private List b = null;
    private volatile boolean f = false;
    private final sy1 g = new a();

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements sy1 {
        a() {
        }

        @Override // defpackage.sy1
        public void a(int i, int i2, Object obj) {
            ug1 w = ug1.w();
            if (w != null) {
                w.A(ug1.this.a);
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b implements sy1 {
        b() {
        }

        @Override // defpackage.sy1
        public void a(int i, int i2, Object obj) {
            synchronized (ug1.k) {
                ug1.k.notify();
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (MT4Application.g()) {
                ug1.this.H();
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class d implements f.a {
        final /* synthetic */ String a;

        d(String str) {
            this.a = str;
        }

        @Override // ug1.f.a
        public void a() {
            synchronized (ug1.m) {
                ug1.p.remove(this.a);
                ug1.o.add(this.a);
            }
        }

        @Override // ug1.f.a
        public void b() {
            synchronized (ug1.m) {
                ug1.p.remove(this.a);
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class e implements sy1 {
        e() {
        }

        @Override // defpackage.sy1
        public void a(int i, int i2, Object obj) {
            net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
            if (r0 != null) {
                String v = ug1.v(r0);
                if (TextUtils.isEmpty(v) || v.equals("MetaQuotes-Demo")) {
                    return;
                }
                ug1.L(v);
                qj0.t(v);
                Publisher.unsubscribe(100, ug1.s);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class f extends y5 {
        private final String c;
        private final boolean d;
        private final a e;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        interface a {
            void a();

            void b();
        }

        public f(String str, boolean z, a aVar) {
            this.c = str;
            this.d = of1.h() | z;
            this.e = aVar;
        }

        private void o(InputStream inputStream, int i) {
            if (inputStream == null || i != 200) {
                this.e.a();
                return;
            }
            StringBuilder j = ji2.j();
            if (TextUtils.isEmpty(this.c) || j == null) {
                this.e.a();
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(this.c);
            sb.append((of1.h() || !this.d) ? "" : "_64");
            String sb2 = sb.toString();
            File file = new File(j.toString(), sb2);
            try {
                synchronized (ug1.n) {
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        boolean p = p(inputStream, fileOutputStream);
                        fileOutputStream.close();
                        if (p) {
                            ug1.n.put(file.getAbsolutePath(), BitmapFactory.decodeFile(file.getAbsolutePath()));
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
                byte[] bArr = new byte[1024];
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
            if (obj instanceof f) {
                f fVar = (f) obj;
                if (TextUtils.equals(fVar.c, this.c) && this.d == fVar.d) {
                    return true;
                }
            }
            return false;
        }

        @Override // defpackage.y5
        public String f() {
            return "IconsLoader";
        }

        @Override // defpackage.y5
        public String g(d6 d6Var) {
            String str = this.c;
            StringBuilder sb = new StringBuilder();
            sb.append(String.format("%1$scdn/mobile/logos/", d6Var.e()));
            sb.append(str.charAt(0));
            sb.append('/');
            sb.append(str);
            sb.append(this.d ? "_64" : "");
            sb.append(".png");
            return sb.toString();
        }

        @Override // defpackage.y5
        public void i(InputStream inputStream, int i) {
            o(inputStream, i);
        }
    }

    private ug1(Context context) {
        b bVar = new b();
        this.h = bVar;
        this.d = new vg1();
        this.e = new c();
        if (context == null) {
            Journal.add("Api", "initialization failed");
        }
        StringBuilder j2 = ji2.j();
        q = j2 != null ? j2.toString() : null;
        if (context != null) {
            A(context);
        }
        Publisher.subscribe(32766, bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean A(Context context) {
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
        B();
        return true;
    }

    private void B() {
        this.b = s();
    }

    public static Bitmap C(String str, boolean z) {
        String str2;
        if (TextUtils.isEmpty(str) || (str2 = q) == null) {
            return null;
        }
        String str3 = str2 + str;
        if (z && !of1.h()) {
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
                N(str, z);
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static Bitmap D(ServerRecord serverRecord, boolean z) {
        if (serverRecord != null) {
            return C(serverRecord.o, z);
        }
        return null;
    }

    public static boolean E(ImageView imageView, ServerRecord serverRecord, boolean z) {
        if (imageView == null || serverRecord == null) {
            return false;
        }
        Bitmap D = D(serverRecord, z);
        if (D != null) {
            imageView.setImageBitmap(D);
            return true;
        }
        imageView.setImageResource(R.drawable.ic_server_default);
        return true;
    }

    private void F(JSONArray jSONArray, List list) {
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            try {
                Object obj = jSONArray.get(i2);
                if (obj instanceof JSONObject) {
                    G((JSONObject) obj, list);
                } else if (obj instanceof JSONArray) {
                    F((JSONArray) obj, list);
                }
            } catch (JSONException unused) {
            }
        }
    }

    private void G(JSONObject jSONObject, List list) {
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            try {
                String next = keys.next();
                Object obj = jSONObject.get(next);
                if (obj instanceof JSONObject) {
                    G((JSONObject) obj, list);
                } else if (obj instanceof JSONArray) {
                    F((JSONArray) obj, list);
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
    public void H() {
        M();
    }

    private void I(d6 d6Var) {
        int i2 = 0;
        while (true) {
            Vector vector = l;
            if (i2 >= vector.size()) {
                return;
            }
            y5 y5Var = (y5) vector.get(i2);
            boolean c2 = y5Var.c(d6Var, new s70());
            boolean z = d6Var.c() != 0;
            if (c2 || !z || y5Var.n() || !y5Var.a()) {
                y5Var.l();
            } else {
                y(y5Var, d6Var);
                i2--;
                d6Var = this.d.h();
            }
            i2++;
        }
    }

    private void J() {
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

    public static void K(String str) {
        vg1.m(str);
        y5.m(str);
    }

    public static void L(String str) {
        r = str;
    }

    private void M() {
        this.f = true;
        J();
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
                    d6 h = this.d.h();
                    if (h != null) {
                        I(h);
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

    public static void N(String str, boolean z) {
        synchronized (m) {
            try {
                HashSet hashSet = p;
                if (!hashSet.contains(str) && !o.contains(str)) {
                    hashSet.add(str);
                    f fVar = new f(str, z, new d(str));
                    int i2 = 0;
                    while (true) {
                        Vector vector = m;
                        if (i2 >= vector.size()) {
                            Vector vector2 = k;
                            synchronized (vector2) {
                                vector.add(fVar);
                                vector2.add(fVar);
                                vector2.notify();
                            }
                            return;
                        }
                        if (fVar.equals(vector.get(i2))) {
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

    public static /* synthetic */ boolean a(y5 y5Var) {
        return y5Var instanceof f;
    }

    public static /* synthetic */ boolean b(y5 y5Var) {
        return y5Var instanceof f;
    }

    public static void m() {
        Vector vector = k;
        synchronized (vector) {
            vector.notify();
        }
    }

    public static void n() {
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 != null && uw1.e()) {
            String u = u(r0);
            if (u == null) {
                u = v(r0);
            }
            L(u);
        }
        if (uw1.e()) {
            qj0.t(r);
        } else {
            q();
        }
        ug1 ug1Var = i;
        if (ug1Var != null) {
            ug1Var.B();
        }
    }

    private void o(Vector vector) {
        for (int i2 = 0; i2 < vector.size(); i2++) {
            ((y5) vector.get(i2)).l();
        }
        vector.clear();
    }

    private static void q() {
        sy1 sy1Var = s;
        if (Publisher.hasHandler(100, sy1Var)) {
            return;
        }
        Publisher.subscribe(100, sy1Var);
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
                        vector3.set(i2 + size, (y5) k.get(i2));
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
            G(new JSONObject(i2), arrayList);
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
        List d3 = uw1.d();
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

    public static ug1 w() {
        return x(null);
    }

    public static ug1 x(Context context) {
        ug1 ug1Var;
        synchronized (j) {
            try {
                if (i == null) {
                    i = new ug1(context);
                }
                ug1Var = i;
            } catch (Throwable th) {
                throw th;
            }
        }
        return ug1Var;
    }

    private void y(y5 y5Var, d6 d6Var) {
        int incrementAndGet = y5Var.a.incrementAndGet();
        this.d.e(d6Var.c());
        Vector vector = k;
        synchronized (vector) {
            if (!hn1.c()) {
                try {
                    vector.wait(Math.min((1 << incrementAndGet) * 1000, 5000));
                } catch (InterruptedException unused) {
                }
            }
        }
    }

    public static void z(Context context) {
        synchronized (j) {
            try {
                if (i == null) {
                    i = new ug1(context);
                }
            } catch (Throwable th) {
                throw th;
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
                vector.removeIf(new Predicate() { // from class: sg1
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        return ug1.a((y5) obj);
                    }
                });
                vector2.removeIf(new Predicate() { // from class: tg1
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        return ug1.b((y5) obj);
                    }
                });
            }
        }
    }
}
