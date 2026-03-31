package net.metaquotes.metatrader4.network;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.widget.Toast;
import defpackage.eu2;
import defpackage.gx0;
import defpackage.j20;
import defpackage.k61;
import defpackage.nu2;
import defpackage.qc0;
import defpackage.qh;
import defpackage.s80;
import defpackage.sh;
import defpackage.u80;
import defpackage.xf1;
import defpackage.y52;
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
import okio.Segment;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class WhiteLabelsLoader {
    public static final a a = new a(null);

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void b(List list) {
            List d = y52.d();
            if (d == null || d.isEmpty() || list == null) {
                return;
            }
            ListIterator listIterator = d.listIterator();
            while (listIterator.hasNext()) {
                String str = (String) listIterator.next();
                Iterator it = list.iterator();
                boolean z = false;
                while (it.hasNext()) {
                    Iterator<qh> it2 = ((BrokerInfo) it.next()).getServers().iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        } else if (k61.a(str, it2.next().f())) {
                            z = true;
                            break;
                        }
                    }
                }
                if (!z) {
                    listIterator.remove();
                }
            }
            y52.h(d);
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class b extends u80 {
        Object m;
        boolean n;
        /* synthetic */ Object o;
        int q;

        b(s80 s80Var) {
            super(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            this.o = obj;
            this.q |= Integer.MIN_VALUE;
            return WhiteLabelsLoader.this.g(null, false, this);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class c extends u80 {
        Object m;
        Object n;
        Object o;
        Object p;
        Object q;
        Object r;
        Object s;
        /* synthetic */ Object t;
        int v;

        c(s80 s80Var) {
            super(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            this.t = obj;
            this.v |= Integer.MIN_VALUE;
            return WhiteLabelsLoader.this.m(null, this);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class d extends u80 {
        Object m;
        Object n;
        Object o;
        Object p;
        Object q;
        /* synthetic */ Object r;
        int t;

        d(s80 s80Var) {
            super(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            this.r = obj;
            this.t |= Integer.MIN_VALUE;
            return WhiteLabelsLoader.this.n(null, null, null, this);
        }
    }

    private final void c(List list) {
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        String p = r0 != null ? r0.p() : null;
        if (k(list, p)) {
            return;
        }
        final Context a2 = MT4Application.s.a();
        if (a2 != null) {
            final String string = a2.getString(R.string.temporary_connection_warning, p);
            k61.d(string, "getString(...)");
            Journal.add("WhiteLabel", string);
            try {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: ud3
                    @Override // java.lang.Runnable
                    public final void run() {
                        WhiteLabelsLoader.d(a2, string);
                    }
                });
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        y52.a(j20.d(p));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(Context context, String str) {
        Toast.makeText(context, str, 1).show();
    }

    private final void e() {
        StringBuilder i = eu2.i();
        if (i == null) {
            Journal.add("WhiteLabel", "Can't obtain terminal object. Labels loading scheduled");
            return;
        }
        Journal.add("WhiteLabel", "No actual servers, clearing...");
        y52.c(true);
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(524288);
        if (processLabels(allocateDirect, allocateDirect.position(), i.toString(), Settings.a("Preferential.LoadInternal", false), null)) {
            Settings.p("Labels.LastUpdateTime", System.currentTimeMillis());
            Settings.p("Labels.Backoff", 10000L);
        }
    }

    private final sh f(List list) {
        sh shVar = (sh) j20.V(list);
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            List list2 = ((sh) it.next()).a;
            k61.d(list2, "brokers");
            arrayList.addAll(list2);
        }
        sh shVar2 = new sh();
        shVar2.b = shVar != null ? shVar.b : null;
        shVar2.a = arrayList;
        return shVar2;
    }

    private final String h(Set set) {
        String c0 = j20.c0(set, ",", null, null, 0, null, null, 62, null);
        nu2 nu2Var = nu2.a;
        String format = String.format("servers=%s&code=mt4", Arrays.copyOf(new Object[]{c0}, 1));
        k61.d(format, "format(...)");
        String a2 = new BrokerSignature().a(format);
        try {
            c0 = URLEncoder.encode(c0, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
        }
        nu2 nu2Var2 = nu2.a;
        String format2 = String.format("servers=%s&signature=%s", Arrays.copyOf(new Object[]{c0, a2}, 2));
        k61.d(format2, "format(...)");
        return format2;
    }

    private final long i() {
        return System.currentTimeMillis() - Settings.d("Labels.LastUpdateTime", 0L);
    }

    private final boolean j(int i) {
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
        e();
        return true;
    }

    private final boolean k(List list, String str) {
        boolean z = false;
        if (list == null) {
            return false;
        }
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Iterator<qh> it2 = ((BrokerInfo) it.next()).getServers().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                qh next = it2.next();
                if (next != null && k61.a(str, next.f())) {
                    z = true;
                    break;
                }
            }
        }
        return z;
    }

    private final boolean l() {
        return i() > 86400000;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:28:0x0093
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1179)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00b5 -> B:20:0x00d7). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object n(defpackage.wm1 r12, java.lang.String r13, java.lang.String r14, defpackage.s80 r15) {
        /*
            Method dump skipped, instructions count: 271
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.metaquotes.metatrader4.network.WhiteLabelsLoader.n(wm1, java.lang.String, java.lang.String, s80):java.lang.Object");
    }

    private final List o(Collection collection, int i) {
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

    static /* synthetic */ List p(WhiteLabelsLoader whiteLabelsLoader, Collection collection, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = Segment.SHARE_MINIMUM;
        }
        return whiteLabelsLoader.o(collection, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object g(java.util.Set r5, boolean r6, defpackage.s80 r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof net.metaquotes.metatrader4.network.WhiteLabelsLoader.b
            if (r0 == 0) goto L13
            r0 = r7
            net.metaquotes.metatrader4.network.WhiteLabelsLoader$b r0 = (net.metaquotes.metatrader4.network.WhiteLabelsLoader.b) r0
            int r1 = r0.q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.q = r1
            goto L18
        L13:
            net.metaquotes.metatrader4.network.WhiteLabelsLoader$b r0 = new net.metaquotes.metatrader4.network.WhiteLabelsLoader$b
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.o
            java.lang.Object r1 = defpackage.l61.e()
            int r2 = r0.q
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r5 = r0.m
            java.util.Set r5 = (java.util.Set) r5
            defpackage.bf2.b(r7)
            goto L51
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            defpackage.bf2.b(r7)
            if (r6 != 0) goto L40
            boolean r7 = r4.l()
            if (r7 == 0) goto L68
        L40:
            java.lang.Object r7 = defpackage.hs2.a(r5)
            r0.m = r7
            r0.n = r6
            r0.q = r3
            java.lang.Object r7 = r4.m(r5, r0)
            if (r7 != r1) goto L51
            return r1
        L51:
            java.util.List r7 = (java.util.List) r7
            if (r7 != 0) goto L58
            b83 r5 = defpackage.b83.a
            return r5
        L58:
            sh r5 = r4.f(r7)
            gx0 r6 = r5.b
            java.util.List r5 = r5.a
            java.lang.String r7 = "brokers"
            defpackage.k61.d(r5, r7)
            r4.q(r6, r5)
        L68:
            b83 r5 = defpackage.b83.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: net.metaquotes.metatrader4.network.WhiteLabelsLoader.g(java.util.Set, boolean, s80):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00b8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x011d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00b1 -> B:10:0x00b4). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m(java.util.Set r13, defpackage.s80 r14) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.metaquotes.metatrader4.network.WhiteLabelsLoader.m(java.util.Set, s80):java.lang.Object");
    }

    public final native boolean processLabels(ByteBuffer byteBuffer, int i, String str, boolean z, Map<String, String> map);

    public final void q(gx0 gx0Var, List list) {
        k61.e(list, "infos");
        Journal.debug("WhiteLabel: Processing labels", new Object[0]);
        if (gx0Var != null) {
            net.metaquotes.metatrader4.terminal.a.t0(gx0Var.b);
        }
        a.C0126a b2 = new net.metaquotes.metatrader4.network.a().b(list);
        List a2 = new net.metaquotes.metatrader4.network.a().a(b2.a());
        a.b(a2);
        if (b2.b().isEmpty()) {
            c(a2);
        }
        String a3 = new xf1().a(a2);
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(524288);
        Charset charset = StandardCharsets.UTF_8;
        k61.d(charset, "UTF_8");
        byte[] bytes = a3.getBytes(charset);
        k61.d(bytes, "getBytes(...)");
        allocateDirect.put(bytes);
        if (processLabels(allocateDirect, allocateDirect.position(), String.valueOf(eu2.i()), Settings.a("Preferential.LoadInternal", false), b2.b())) {
            Settings.p("Labels.LastUpdateTime", System.currentTimeMillis());
            Settings.p("Labels.Backoff", 10000L);
        }
        Journal.add("WhiteLabel", "Labels request finished");
    }
}
