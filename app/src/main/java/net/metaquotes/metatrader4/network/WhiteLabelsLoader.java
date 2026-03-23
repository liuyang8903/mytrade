package net.metaquotes.metatrader4.network;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.widget.Toast;
import defpackage.ct0;
import defpackage.gh;
import defpackage.ih;
import defpackage.j10;
import defpackage.ji2;
import defpackage.n70;
import defpackage.p70;
import defpackage.qi2;
import defpackage.qu2;
import defpackage.sa0;
import defpackage.uw1;
import defpackage.v11;
import defpackage.va1;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import net.metaquotes.metatrader4.MT4Application;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.network.WhiteLabelsLoader;
import net.metaquotes.metatrader4.network.a;
import net.metaquotes.metatrader4.tools.Journal;
import net.metaquotes.metatrader4.tools.Settings;
import net.metaquotes.tools.BrokerSignature;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class WhiteLabelsLoader {
    public static final a a = new a(null);

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void b(List list) {
            List d = uw1.d();
            if (d == null || d.isEmpty() || list == null) {
                return;
            }
            ListIterator listIterator = d.listIterator();
            while (listIterator.hasNext()) {
                String str = (String) listIterator.next();
                Iterator it = list.iterator();
                boolean z = false;
                while (it.hasNext()) {
                    Iterator<gh> it2 = ((BrokerInfo) it.next()).getServers().iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        } else if (v11.a(str, it2.next().f())) {
                            z = true;
                            break;
                        }
                    }
                }
                if (!z) {
                    listIterator.remove();
                }
            }
            uw1.h(d);
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class b extends p70 {
        Object p;
        boolean q;
        /* synthetic */ Object r;
        int t;

        b(n70 n70Var) {
            super(n70Var);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            this.r = obj;
            this.t |= Integer.MIN_VALUE;
            return WhiteLabelsLoader.this.f(null, false, this);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class c extends p70 {
        Object p;
        Object q;
        Object r;
        Object s;
        Object t;
        Object u;
        Object v;
        Object w;
        /* synthetic */ Object x;
        int z;

        c(n70 n70Var) {
            super(n70Var);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            this.x = obj;
            this.z |= Integer.MIN_VALUE;
            return WhiteLabelsLoader.this.l(null, this);
        }
    }

    private final void b(List list) {
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        String p = r0 != null ? r0.p() : null;
        if (j(list, p)) {
            return;
        }
        final Context d = MT4Application.d();
        if (d != null) {
            final String string = d.getString(R.string.temporary_connection_warning, p);
            v11.d(string, "getString(...)");
            Journal.add("WhiteLabel", string);
            try {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: zz2
                    @Override // java.lang.Runnable
                    public final void run() {
                        WhiteLabelsLoader.c(d, string);
                    }
                });
            } catch (Exception e) {
                e.printStackTrace();
                qu2 qu2Var = qu2.a;
            }
        }
        uw1.a(j10.d(p));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(Context context, String str) {
        Toast.makeText(context, str, 1).show();
    }

    private final void d() {
        StringBuilder j = ji2.j();
        if (j == null) {
            Journal.add("WhiteLabel", "Can't obtain terminal object. Labels loading scheduled");
            return;
        }
        Journal.add("WhiteLabel", "No actual servers, clearing...");
        uw1.c(true);
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(524288);
        if (processLabels(allocateDirect, allocateDirect.position(), j.toString(), Settings.a("Preferential.LoadInternal", false), null)) {
            Settings.p("Labels.LastUpdateTime", System.currentTimeMillis());
            Settings.p("Labels.Backoff", 10000L);
        }
    }

    private final ih e(List list) {
        ih ihVar = (ih) j10.Q(list);
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            List list2 = ((ih) it.next()).a;
            v11.d(list2, "brokers");
            arrayList.addAll(list2);
        }
        ih ihVar2 = new ih();
        ihVar2.b = ihVar != null ? ihVar.b : null;
        ihVar2.a = arrayList;
        return ihVar2;
    }

    private final String g(Set set) {
        String X = j10.X(set, ",", null, null, 0, null, null, 62, null);
        qi2 qi2Var = qi2.a;
        String format = String.format("servers=%s&code=mt4", Arrays.copyOf(new Object[]{X}, 1));
        v11.d(format, "format(...)");
        String a2 = new BrokerSignature().a(format);
        try {
            X = URLEncoder.encode(X, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
        }
        qi2 qi2Var2 = qi2.a;
        String format2 = String.format("servers=%s&signature=%s", Arrays.copyOf(new Object[]{X, a2}, 2));
        v11.d(format2, "format(...)");
        return format2;
    }

    private final long h() {
        return System.currentTimeMillis() - Settings.d("Labels.LastUpdateTime", 0L);
    }

    private final boolean i(int i) {
        Journal.debug("WhiteLabels: Request failed [" + i + "]", new Object[0]);
        if (i == 304) {
            Journal.debug("WhiteLabels: All labels up to date", new Object[0]);
            return true;
        }
        if (i != 410) {
            Journal.add("WhiteLabels", "Error while loading labels. Code: " + i);
            return false;
        }
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        String p = r0 != null ? r0.p() : null;
        if (p != null) {
            Journal.add("WhiteLabel", "Server " + p + " no longer exists");
        }
        d();
        return true;
    }

    private final boolean j(List list, String str) {
        boolean z = false;
        if (list == null) {
            return false;
        }
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Iterator<gh> it2 = ((BrokerInfo) it.next()).getServers().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                gh next = it2.next();
                if (next != null && v11.a(str, next.f())) {
                    z = true;
                    break;
                }
            }
        }
        return z;
    }

    private final boolean k() {
        return h() > 86400000;
    }

    private final List m(Collection collection, int i) {
        if (collection == null || collection.isEmpty()) {
            return new ArrayList();
        }
        ArrayDeque arrayDeque = new ArrayDeque(collection);
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        arrayList.add(hashSet);
        int i2 = 0;
        while (!arrayDeque.isEmpty()) {
            String str = (String) arrayDeque.poll();
            if (str != null) {
                i2 = i2 + (i2 > 0 ? 1 : 0) + str.length();
                if (i2 < i) {
                    hashSet.add(str);
                } else {
                    hashSet = new HashSet();
                    arrayList.add(hashSet);
                    hashSet.add(str);
                    i2 = str.length();
                }
            }
        }
        return arrayList;
    }

    static /* synthetic */ List n(WhiteLabelsLoader whiteLabelsLoader, Collection collection, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 1024;
        }
        return whiteLabelsLoader.m(collection, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object f(java.util.Set r5, boolean r6, defpackage.n70 r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof net.metaquotes.metatrader4.network.WhiteLabelsLoader.b
            if (r0 == 0) goto L13
            r0 = r7
            net.metaquotes.metatrader4.network.WhiteLabelsLoader$b r0 = (net.metaquotes.metatrader4.network.WhiteLabelsLoader.b) r0
            int r1 = r0.t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.t = r1
            goto L18
        L13:
            net.metaquotes.metatrader4.network.WhiteLabelsLoader$b r0 = new net.metaquotes.metatrader4.network.WhiteLabelsLoader$b
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.r
            java.lang.Object r1 = defpackage.w11.c()
            int r2 = r0.t
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r5 = r0.p
            java.util.Set r5 = (java.util.Set) r5
            defpackage.g52.b(r7)
            goto L51
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            defpackage.g52.b(r7)
            if (r6 != 0) goto L40
            boolean r7 = r4.k()
            if (r7 == 0) goto L68
        L40:
            java.lang.Object r7 = defpackage.zg2.a(r5)
            r0.p = r7
            r0.q = r6
            r0.t = r3
            java.lang.Object r7 = r4.l(r5, r0)
            if (r7 != r1) goto L51
            return r1
        L51:
            java.util.List r7 = (java.util.List) r7
            if (r7 != 0) goto L58
            qu2 r5 = defpackage.qu2.a
            return r5
        L58:
            ih r5 = r4.e(r7)
            ct0 r6 = r5.b
            java.util.List r5 = r5.a
            java.lang.String r7 = "brokers"
            defpackage.v11.d(r5, r7)
            r4.o(r6, r5)
        L68:
            qu2 r5 = defpackage.qu2.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: net.metaquotes.metatrader4.network.WhiteLabelsLoader.f(java.util.Set, boolean, n70):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0183 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00fa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00f1 -> B:13:0x00f4). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object l(java.util.Set r18, defpackage.n70 r19) {
        /*
            Method dump skipped, instructions count: 388
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.metaquotes.metatrader4.network.WhiteLabelsLoader.l(java.util.Set, n70):java.lang.Object");
    }

    public final void o(ct0 ct0Var, List list) {
        v11.e(list, "infos");
        Journal.debug("WhiteLabel: Processing labels", new Object[0]);
        if (ct0Var != null) {
            net.metaquotes.metatrader4.terminal.a.t0(ct0Var.b);
        }
        a.C0136a b2 = new net.metaquotes.metatrader4.network.a().b(list);
        List a2 = new net.metaquotes.metatrader4.network.a().a(b2.a());
        a.b(a2);
        if (b2.b().isEmpty()) {
            b(a2);
        }
        String a3 = new va1().a(a2);
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(524288);
        Charset charset = StandardCharsets.UTF_8;
        v11.d(charset, "UTF_8");
        byte[] bytes = a3.getBytes(charset);
        v11.d(bytes, "getBytes(...)");
        allocateDirect.put(bytes);
        if (processLabels(allocateDirect, allocateDirect.position(), String.valueOf(ji2.j()), Settings.a("Preferential.LoadInternal", false), b2.b())) {
            Settings.p("Labels.LastUpdateTime", System.currentTimeMillis());
            Settings.p("Labels.Backoff", 10000L);
        }
        Journal.add("WhiteLabel", "Labels request finished");
    }

    public final native boolean processLabels(ByteBuffer byteBuffer, int i, String str, boolean z, Map<String, String> map);
}
