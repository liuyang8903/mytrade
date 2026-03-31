package net.metaquotes.channels;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.text.util.Linkify;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.af2;
import defpackage.al0;
import defpackage.av;
import defpackage.b22;
import defpackage.dm1;
import defpackage.e82;
import defpackage.ea2;
import defpackage.en;
import defpackage.fc0;
import defpackage.ho1;
import defpackage.ih0;
import defpackage.kd3;
import defpackage.lf0;
import defpackage.lz;
import defpackage.lz1;
import defpackage.ma2;
import defpackage.md;
import defpackage.nl1;
import defpackage.py1;
import defpackage.pz1;
import defpackage.qy1;
import defpackage.rb;
import defpackage.t92;
import defpackage.td3;
import defpackage.w03;
import defpackage.ww0;
import defpackage.yj1;
import defpackage.za2;
import defpackage.ze;
import defpackage.zj1;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.metaquotes.channels.q0;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class q0 extends RecyclerView.h implements av {
    private final qy1 d;
    private RecyclerView e;
    private final Context f;
    private ChatDialog g;
    protected final ho1 j;
    private final b22 k;
    private final pz1 l;
    private final lz1 m;
    private final ih0 n;
    private final e2 o;
    private final kd3 p;
    private final DownloadDispatcher q;
    private final td3 r;
    private qy1 s;
    private long i = 0;
    public LinkedList t = new LinkedList();
    private boolean u = false;
    private final Map v = new HashMap();
    private int h = N();

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements qy1 {
        final /* synthetic */ HashSet a;

        a(HashSet hashSet) {
            this.a = hashSet;
        }

        @Override // defpackage.qy1
        public /* synthetic */ void a(Object obj) {
            py1.b(this, obj);
        }

        @Override // defpackage.qy1
        public void b(Object obj) {
            if (obj instanceof PushMessage) {
                PushMessage pushMessage = (PushMessage) obj;
                if (q0.this.U()) {
                    long id = pushMessage.getId();
                    if (this.a.contains(Long.valueOf(id))) {
                        this.a.remove(Long.valueOf(id));
                    } else {
                        this.a.add(Long.valueOf(id));
                    }
                    q0.this.j.q(this.a);
                }
            }
            if (!q0.this.U() && (obj instanceof ChatMessage)) {
                q0.this.l.a((ChatMessage) obj);
            }
            q0.this.n();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class b {
        h a;
        Object b;
        Object c;
        Object d;

        public b(h hVar, Object obj, Object obj2, Object obj3) {
            this.a = hVar;
            this.b = obj;
            this.c = obj2;
            this.d = obj3;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class c extends h {
        public c(View view) {
            super(view);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class e extends h {
        private final TextView w;
        private ChatMessage x;
        private ChatDialog y;
        private final e2 z;

        public e(View view, e2 e2Var) {
            super(view);
            this.z = e2Var;
            this.w = (TextView) view.findViewById(ma2.r2);
            view.setClickable(false);
            Publisher.subscribe(1020, new e82() { // from class: net.metaquotes.channels.t0
                @Override // defpackage.e82
                public final void a(int i, int i2, Object obj) {
                    q0.e.this.U(i, i2, obj);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void U(int i, int i2, Object obj) {
            if (i == 0) {
                V();
            }
        }

        private void V() {
            ChatMessage chatMessage = this.x;
            if (chatMessage != null) {
                this.w.setText(new zj1().a(this.a.getResources(), this.x, this.y, this.z.l1(chatMessage.author)));
            }
        }

        @Override // net.metaquotes.channels.q0.h
        protected void Q(ChatMessage chatMessage, ChatMessage chatMessage2, ChatDialog chatDialog) {
            this.x = chatMessage;
            this.y = chatDialog;
            V();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class f implements Linkify.MatchFilter {
        f() {
        }

        @Override // android.text.util.Linkify.MatchFilter
        public boolean acceptMatch(CharSequence charSequence, int i, int i2) {
            return i <= 0 || charSequence.charAt(i - 1) != '@';
        }
    }

    public q0(ChatDialog chatDialog, ho1 ho1Var, Context context, b22 b22Var, qy1 qy1Var, e2 e2Var, ih0 ih0Var, lz1 lz1Var, kd3 kd3Var, DownloadDispatcher downloadDispatcher, pz1 pz1Var, td3 td3Var) {
        this.d = qy1Var;
        this.g = chatDialog;
        this.j = ho1Var;
        this.f = context;
        this.k = b22Var;
        this.l = pz1Var;
        this.o = e2Var;
        this.n = ih0Var;
        this.m = lz1Var;
        this.p = kd3Var;
        this.q = downloadDispatcher;
        this.r = td3Var;
    }

    private void L(b bVar) {
        this.t.add(bVar);
    }

    private void M(h hVar, Object obj, Object obj2, Object obj3) {
        boolean z = obj2 instanceof PushMessage;
        long j = obj2 instanceof ChatMessage ? ((ChatMessage) obj2).id : 0L;
        if (z) {
            j = ((PushMessage) obj2).id;
        }
        if (hVar instanceof d) {
            b0((d) hVar, j);
        }
        if (j != 0) {
            hVar.S(obj, obj2, this.i);
            hVar.P(obj2, obj3, this.g);
        }
    }

    private View Q(int i, ViewGroup viewGroup) {
        return LayoutInflater.from(this.f).inflate(i != 1 ? i != 2 ? za2.R : za2.Q : za2.T, viewGroup, false);
    }

    private h R(View view, int i) {
        return i != 1 ? i != 2 ? new d(view, this.k, this.d, this.m, this.o, this.n, this.p, this.q, this.r) : new c(view) : new e(view, this.o);
    }

    private int T(Object obj) {
        if (obj instanceof ChatServiceMessage) {
            return ((ChatServiceMessage) obj).getSubType() == 252 ? 2 : 1;
        }
        return 0;
    }

    private void b0(d dVar, long j) {
        HashSet hashSet = (HashSet) this.j.f();
        if (!U() || hashSet == null) {
            dVar.C0(8, false);
        } else {
            dVar.C0(0, hashSet.contains(Long.valueOf(j)));
            dVar.t0(new a(hashSet));
        }
    }

    private void c0(UUID uuid) {
        if (this.v.containsKey(uuid)) {
            Publisher.unsubscribe(1020, (e82) this.v.get(uuid));
            this.v.remove(uuid);
        }
    }

    public int N() {
        e2 e2Var;
        ChatDialog chatDialog = this.g;
        if (chatDialog == null || (e2Var = this.o) == null) {
            return 0;
        }
        return (int) e2Var.M0(chatDialog.id);
    }

    public void O() {
        Z(0L);
    }

    public View P(int i) {
        Object S = S(i - 1, false);
        Object S2 = S(i, false);
        Object S3 = S(i + 1, false);
        int T = T(S2);
        View Q = Q(T, null);
        b bVar = new b(R(Q, T), S, S2, S3);
        M(bVar.a, bVar.b, bVar.c, bVar.d);
        return Q;
    }

    protected Object S(int i, boolean z) {
        if (i < 0 || i >= this.o.M0(this.g.id)) {
            return null;
        }
        return this.o.N0(this.g.id, i);
    }

    protected boolean U() {
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public void w(h hVar, int i) {
        Object S = S(i - 1, true);
        Object S2 = S(i, true);
        Object S3 = S(i + 1, true);
        if (S2 == null) {
            return;
        }
        b bVar = new b(hVar, S, S2, S3);
        if (this.u) {
            L(bVar);
        } else {
            M(bVar.a, bVar.b, bVar.c, bVar.d);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* renamed from: W, reason: merged with bridge method [inline-methods] */
    public h y(ViewGroup viewGroup, int i) {
        return R(Q(i, viewGroup), i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* renamed from: X, reason: merged with bridge method [inline-methods] */
    public void B(h hVar) {
        if (hVar instanceof d) {
            final d dVar = (d) hVar;
            e82 e82Var = new e82() { // from class: cv
                @Override // defpackage.e82
                public final void a(int i, int i2, Object obj) {
                    q0.d.this.o0(i, obj);
                }
            };
            this.v.put(hVar.v, e82Var);
            Publisher.subscribe(1020, e82Var);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* renamed from: Y, reason: merged with bridge method [inline-methods] */
    public void C(h hVar) {
        c0(hVar.v);
    }

    public void Z(long j) {
        this.i = j;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int a() {
        return this.h;
    }

    public void a0(qy1 qy1Var) {
        this.s = qy1Var;
    }

    @Override // defpackage.av
    public void b() {
        this.u = true;
    }

    @Override // defpackage.av
    public void c() {
        this.o.Y0();
        Iterator it = this.t.iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            M(bVar.a, bVar.b, bVar.c, bVar.d);
        }
        this.t.clear();
        this.u = false;
    }

    @Override // defpackage.av
    public void d() {
        ChatDialog chatDialog = this.g;
        ChatDialog J = chatDialog == null ? null : this.o.J(chatDialog.id);
        if (J != null) {
            this.g = J;
        }
        this.h = N();
        if (this.u) {
            return;
        }
        n();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public long i(int i) {
        Object S = S(i, false);
        if (S instanceof ChatMessage) {
            return ((ChatMessage) S).id;
        }
        if (S instanceof PushMessage) {
            return ((PushMessage) S).getId();
        }
        return 0L;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int j(int i) {
        return T(S(i, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public void v(RecyclerView recyclerView) {
        super.v(recyclerView);
        this.e = recyclerView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public void z(RecyclerView recyclerView) {
        ArrayList arrayList = new ArrayList(this.v.keySet());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            c0((UUID) obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public class d extends h {
        private final TextView A;
        private final TextView B;
        private final TextView C;
        private final ImageView D;
        private final LinearLayout E;
        private final View F;
        private final ImageView G;
        private final CheckBox H;
        private final LinearLayout I;
        private final ze J;
        private final TextView K;
        private final TextView L;
        private final ImageView M;
        private final View N;
        private final Button O;
        private ChatMessage P;
        private ChatMessage Q;
        private PushMessage R;
        private PushMessage S;
        private ChatDialog T;
        private final RecyclerView U;
        private final RecyclerView V;
        private final ww0 W;
        private final yj1 X;
        private qy1 Y;
        private final qy1 Z;
        private final e2 a0;
        private final td3 b0;
        private final Pattern w;
        private final Pattern x;
        private final f y;
        private final g z;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        class a implements qy1 {
            final /* synthetic */ q0 a;
            final /* synthetic */ lz1 b;
            final /* synthetic */ View c;

            a(q0 q0Var, lz1 lz1Var, View view) {
                this.a = q0Var;
                this.b = lz1Var;
                this.c = view;
            }

            @Override // defpackage.qy1
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public void b(MessageAttachment messageAttachment) {
                this.b.a(messageAttachment, this.c.getContext());
            }

            @Override // defpackage.qy1
            /* renamed from: d, reason: merged with bridge method [inline-methods] */
            public void a(MessageAttachment messageAttachment) {
                if (d.this.Z == null || d.this.P == null) {
                    return;
                }
                d.this.Z.a(d.this.P);
            }
        }

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        class b implements qy1 {
            final /* synthetic */ q0 a;
            final /* synthetic */ lz1 b;
            final /* synthetic */ View c;

            b(q0 q0Var, lz1 lz1Var, View view) {
                this.a = q0Var;
                this.b = lz1Var;
                this.c = view;
            }

            @Override // defpackage.qy1
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public void b(MessageAttachment messageAttachment) {
                this.b.a(messageAttachment, this.c.getContext());
            }

            @Override // defpackage.qy1
            /* renamed from: d, reason: merged with bridge method [inline-methods] */
            public void a(MessageAttachment messageAttachment) {
                if (d.this.Z == null || d.this.P == null) {
                    return;
                }
                d.this.Z.a(d.this.P);
            }
        }

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        class c implements af2 {
            c() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void e() {
                d.this.r0(null);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void f(Bitmap bitmap) {
                d.this.r0(bitmap);
            }

            @Override // defpackage.af2
            public void b(Exception exc) {
                d.this.I.post(new Runnable() { // from class: net.metaquotes.channels.r0
                    @Override // java.lang.Runnable
                    public final void run() {
                        q0.d.c.this.e();
                    }
                });
            }

            @Override // defpackage.af2
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public void a(final Bitmap bitmap) {
                d.this.I.post(new Runnable() { // from class: net.metaquotes.channels.s0
                    @Override // java.lang.Runnable
                    public final void run() {
                        q0.d.c.this.f(bitmap);
                    }
                });
            }
        }

        public d(View view, b22 b22Var, qy1 qy1Var, lz1 lz1Var, e2 e2Var, ih0 ih0Var, kd3 kd3Var, DownloadDispatcher downloadDispatcher, td3 td3Var) {
            super(view);
            this.w = Pattern.compile("((metatrader4):\\/\\/)([\\a-zA-Z0-9 -\ud7ff豈-﷏ﷰ-\uffef\\/]*)*\\/?");
            this.x = Pattern.compile("((metatrader5):\\/\\/)([\\a-zA-Z0-9 -\ud7ff豈-﷏ﷰ-\uffef\\/]*)*\\/?");
            this.y = new f();
            this.z = new g();
            this.Z = qy1Var;
            this.b0 = td3Var;
            this.A = (TextView) view.findViewById(ma2.g4);
            TextView textView = (TextView) view.findViewById(ma2.Z3);
            this.B = textView;
            this.C = (TextView) view.findViewById(ma2.c4);
            this.D = (ImageView) view.findViewById(ma2.C3);
            this.E = (LinearLayout) view.findViewById(ma2.d4);
            View findViewById = view.findViewById(ma2.o0);
            this.F = findViewById;
            this.G = (ImageView) view.findViewById(ma2.t4);
            CheckBox checkBox = (CheckBox) view.findViewById(ma2.E0);
            this.H = checkBox;
            LinearLayout linearLayout = (LinearLayout) view.findViewById(ma2.b1);
            this.I = linearLayout;
            TextView textView2 = (TextView) view.findViewById(ma2.f1);
            this.K = textView2;
            TextView textView3 = (TextView) view.findViewById(ma2.e1);
            this.L = textView3;
            this.M = (ImageView) view.findViewById(ma2.d1);
            ze t = new ze(view.getContext(), view, e2Var).t();
            this.J = t;
            this.N = view.findViewById(ma2.S2);
            this.O = (Button) view.findViewById(ma2.w);
            this.a0 = e2Var;
            if (checkBox != null) {
                checkBox.setOnClickListener(new View.OnClickListener() { // from class: fv
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        q0.d.this.g0(view2);
                    }
                });
            }
            a aVar = new a(q0.this, lz1Var, view);
            b bVar = new b(q0.this, lz1Var, view);
            ww0 ww0Var = new ww0(aVar, kd3Var, e2Var);
            this.W = ww0Var;
            RecyclerView recyclerView = (RecyclerView) view.findViewById(ma2.n1);
            this.U = recyclerView;
            recyclerView.setAdapter(ww0Var);
            yj1 yj1Var = new yj1(b22Var, ih0Var, bVar, e2Var, downloadDispatcher);
            this.X = yj1Var;
            RecyclerView recyclerView2 = (RecyclerView) view.findViewById(ma2.k);
            this.V = recyclerView2;
            recyclerView2.setAdapter(yj1Var);
            u0(findViewById, textView, linearLayout, textView2, textView3, t.f());
        }

        private void A0() {
            boolean z = this.P.author == this.a0.D();
            boolean f0 = f0(this.T, this.P, this.Q);
            x0(this.G.getContext(), this.G, this.P, this.T, f0);
            ChatUser l1 = this.a0.l1(this.P.author);
            String b2 = l1 == null ? null : lz.b(l1);
            if (this.A != null) {
                ChatDialog chatDialog = this.T;
                if (chatDialog == null || chatDialog.type != 3 || chatDialog.hasPermissionModerator()) {
                    ChatDialog chatDialog2 = this.T;
                    if (chatDialog2 == null || chatDialog2.type == 1) {
                        this.A.setVisibility(8);
                    } else {
                        int[] generateAvatar = ChatUser.generateAvatar(b2);
                        this.A.setVisibility(z ? 8 : 0);
                        this.A.setText(b2);
                        this.A.setTextColor(generateAvatar[0]);
                    }
                } else {
                    String a2 = lf0.a(this.T);
                    int[] generateAvatar2 = ChatUser.generateAvatar(a2);
                    this.A.setVisibility(z ? 8 : 0);
                    this.A.setText(a2);
                    this.A.setTextColor(generateAvatar2[0]);
                }
            }
            z0(this.B, this.P.payload);
            this.C.setText(D0(this.P.time));
            Integer m0 = m0(this.P, this.T);
            if (m0 != null) {
                this.D.setVisibility(0);
                ImageView imageView = this.D;
                imageView.setImageDrawable(imageView.getResources().getDrawable(m0.intValue()));
            } else {
                this.D.setVisibility(8);
            }
            v0(this.P, f0);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (MessageAttachment messageAttachment : this.P.getAttachments()) {
                if (messageAttachment.isImage()) {
                    arrayList.add(messageAttachment);
                } else {
                    arrayList2.add(messageAttachment);
                }
            }
            if (arrayList.size() > 0) {
                this.W.S(arrayList);
                this.U.setVisibility(0);
            } else {
                this.W.S(new ArrayList());
                this.U.setVisibility(8);
            }
            if (arrayList2.size() > 0) {
                this.X.S(arrayList2);
                this.V.setVisibility(0);
            } else {
                this.X.S(new ArrayList());
                this.V.setVisibility(8);
            }
            w0(d0(this.P.getTags()), false);
            y0(this.P.getTags());
        }

        private void B0(Resources resources, PushMessage pushMessage, PushMessage pushMessage2) {
            boolean z = pushMessage2 != null && pushMessage.getTime() / 86400000 == pushMessage2.getTime() / 86400000;
            z0(this.B, pushMessage.getPayload());
            this.C.setText(D0(pushMessage.getTime()));
            if (this.F != null && resources != null) {
                this.F.setBackground(new rb(resources.getColor(t92.j), resources.getColor(t92.i), false, !z));
            }
            this.G.setVisibility(8);
            TextView textView = this.A;
            if (textView != null) {
                textView.setVisibility(0);
                this.A.setText(pushMessage.getAuthor());
            }
            w0(d0(pushMessage.getTags()), true);
        }

        private String D0(long j) {
            return fc0.b(this.a.getContext(), j);
        }

        private EnrichMessageTag d0(List list) {
            if (list == null) {
                return null;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                MessageTag messageTag = (MessageTag) it.next();
                if (messageTag instanceof EnrichMessageTag) {
                    return (EnrichMessageTag) messageTag;
                }
            }
            return null;
        }

        private Bitmap e0(al0 al0Var) {
            if (al0Var == null || al0Var.b() <= 0 || al0Var.c() <= 0) {
                return null;
            }
            Bitmap createBitmap = Bitmap.createBitmap(al0Var.c(), al0Var.b(), Bitmap.Config.ARGB_8888);
            this.a.measure(View.MeasureSpec.makeMeasureSpec((int) nl1.d(), 1073741824), 0);
            int measuredWidth = this.M.getMeasuredWidth();
            return createBitmap.getWidth() * 2 > measuredWidth ? md.b(createBitmap, measuredWidth, createBitmap.getHeight()) : createBitmap;
        }

        private boolean f0(ChatDialog chatDialog, ChatMessage chatMessage, ChatMessage chatMessage2) {
            if (chatDialog == null || chatDialog.type != 3) {
                return chatMessage2 != null && !(chatMessage2 instanceof ChatServiceMessage) && chatMessage2.author == chatMessage.author && chatMessage.time / 86400000 == chatMessage2.time / 86400000;
            }
            long D = this.a0.D();
            return chatMessage2 != null && !(chatMessage2 instanceof ChatServiceMessage) && (chatMessage2 != null && (chatMessage2.author > D ? 1 : (chatMessage2.author == D ? 0 : -1)) == 0) == ((chatMessage.author > D ? 1 : (chatMessage.author == D ? 0 : -1)) == 0) && chatMessage.time / 86400000 == chatMessage2.time / 86400000;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void g0(View view) {
            Object obj = this.P;
            if (obj == null) {
                obj = this.R;
            }
            qy1 qy1Var = this.Y;
            if (qy1Var == null || obj == null) {
                return;
            }
            qy1Var.b(obj);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void h0(EnrichMessageTag enrichMessageTag, View view) {
            n0(enrichMessageTag.getUrl());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void i0(EnrichMessageTag enrichMessageTag, View view) {
            n0(enrichMessageTag.getUrl());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ boolean j0(View view) {
            ChatMessage chatMessage;
            qy1 qy1Var = this.Z;
            if (qy1Var == null || (chatMessage = this.P) == null) {
                return true;
            }
            qy1Var.a(chatMessage);
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void k0(EnrichMessageTag enrichMessageTag, View view) {
            p0(enrichMessageTag);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void l0(EnrichMessageTag enrichMessageTag, View view) {
            n0(enrichMessageTag.getUrl());
        }

        private Integer m0(ChatMessage chatMessage, ChatDialog chatDialog) {
            if (chatMessage == null || chatDialog == null || chatMessage.id < 0 || chatDialog.totalUsers <= 1 || chatMessage.author != this.a0.D()) {
                return null;
            }
            return Integer.valueOf(chatMessage.id <= chatDialog.lastSeen ? ea2.l : ea2.m);
        }

        private void n0(String str) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.b0.a(this.a.getContext(), str);
        }

        private void p0(EnrichMessageTag enrichMessageTag) {
            this.N.setVisibility(8);
            if (q0.this.s != null) {
                q0.this.s.b(enrichMessageTag);
            }
        }

        private void q0(int i, int i2, boolean z, boolean z2) {
            rb rbVar;
            Drawable background = this.F.getBackground();
            if (background instanceof rb) {
                rbVar = (rb) background;
                rbVar.a(i, i2, z, z2);
            } else {
                rbVar = new rb(i, i2, z, z2);
            }
            this.F.setBackground(rbVar);
            this.M.setBackgroundColor(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void r0(Bitmap bitmap) {
            boolean z = false;
            this.N.setVisibility(bitmap == null ? 0 : 8);
            if (bitmap == null) {
                this.M.setImageResource(ea2.c);
                return;
            }
            if (bitmap.getWidth() < 150 && bitmap.getHeight() < 150) {
                z = true;
            }
            this.M.setAdjustViewBounds(!z);
            this.M.setScaleType(z ? ImageView.ScaleType.FIT_START : ImageView.ScaleType.FIT_XY);
            this.M.setImageBitmap(bitmap);
        }

        private void s0(final EnrichMessageTag enrichMessageTag) {
            w03.c(this.K, enrichMessageTag.getTitle());
            w03.c(this.L, enrichMessageTag.getDescription());
            z0(this.K, enrichMessageTag.getTitle());
            z0(this.L, enrichMessageTag.getDescription());
            this.K.setOnClickListener(new View.OnClickListener() { // from class: hv
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    q0.d.this.h0(enrichMessageTag, view);
                }
            });
            this.L.setOnClickListener(new View.OnClickListener() { // from class: iv
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    q0.d.this.i0(enrichMessageTag, view);
                }
            });
        }

        private void u0(View... viewArr) {
            for (View view : viewArr) {
                if (view != null) {
                    view.setOnLongClickListener(new View.OnLongClickListener() { // from class: gv
                        @Override // android.view.View.OnLongClickListener
                        public final boolean onLongClick(View view2) {
                            boolean j0;
                            j0 = q0.d.this.j0(view2);
                            return j0;
                        }
                    });
                }
            }
        }

        private void w0(final EnrichMessageTag enrichMessageTag, boolean z) {
            if (enrichMessageTag == null) {
                this.I.setVisibility(8);
                return;
            }
            this.O.setOnClickListener(new View.OnClickListener() { // from class: dv
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    q0.d.this.k0(enrichMessageTag, view);
                }
            });
            s0(enrichMessageTag);
            this.I.setVisibility(0);
            this.I.setOnClickListener(new View.OnClickListener() { // from class: ev
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    q0.d.this.l0(enrichMessageTag, view);
                }
            });
            al0 preview = enrichMessageTag.getPreview();
            this.M.setVisibility(preview == null ? 8 : 0);
            if (preview != null) {
                r0(e0(preview));
                c cVar = new c();
                if (z) {
                    this.a0.h0(dm1.Enrichment, preview.a(), cVar);
                } else {
                    this.a0.g0(this.P.id, preview.a(), cVar);
                }
            }
            int id = (this.I.getVisibility() == 0 ? this.I : this.B).getId();
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.E.getLayoutParams();
            layoutParams.addRule(8, id);
            this.E.setLayoutParams(layoutParams);
        }

        private void x0(Context context, ImageView imageView, ChatMessage chatMessage, ChatDialog chatDialog, boolean z) {
            short s;
            boolean z2 = chatMessage.author == this.a0.D();
            if (z2 || chatDialog == null || (s = chatDialog.type) == 1 || (s == 3 && chatDialog.permissions == 0)) {
                imageView.setVisibility(z2 ? 4 : 8);
                return;
            }
            if (z) {
                imageView.setVisibility(4);
                return;
            }
            ChatUser l1 = this.a0.l1(chatMessage.author);
            if (l1 == null) {
                imageView.setVisibility(4);
                return;
            }
            if (chatDialog.type != 3 || chatDialog.hasPermissionModerator()) {
                imageView.setImageDrawable(en.b(context, this.a0, l1));
            } else {
                imageView.setImageDrawable(en.a(context, this.a0, chatDialog));
            }
            imageView.setVisibility(0);
        }

        private void z0(TextView textView, String str) {
            if (textView == null) {
                return;
            }
            textView.setText(str);
            try {
                ChatLinks.f(textView, 15, null);
                ChatLinks.b(textView, this.w, "metatrader4://", this.y, this.z, null);
                ChatLinks.b(textView, this.x, "metatrader5://", this.y, this.z, null);
            } catch (RuntimeException unused) {
            }
        }

        public void C0(int i, boolean z) {
            CheckBox checkBox = this.H;
            if (checkBox != null) {
                checkBox.setVisibility(i);
                this.H.setChecked(z);
            }
        }

        @Override // net.metaquotes.channels.q0.h
        protected void Q(ChatMessage chatMessage, ChatMessage chatMessage2, ChatDialog chatDialog) {
            this.R = null;
            this.S = null;
            this.P = chatMessage;
            this.Q = chatMessage2;
            this.T = chatDialog;
            if (chatMessage != null) {
                A0();
            }
        }

        @Override // net.metaquotes.channels.q0.h
        protected void R(PushMessage pushMessage, PushMessage pushMessage2, ChatDialog chatDialog) {
            this.P = null;
            this.Q = null;
            this.R = pushMessage;
            this.S = pushMessage2;
            this.T = chatDialog;
            if (pushMessage != null) {
                B0(this.a.getResources(), this.R, this.S);
            }
        }

        public void o0(int i, Object obj) {
            ChatDialog chatDialog;
            if (i == 2) {
                ChatMessage chatMessage = this.P;
                if (chatMessage == null) {
                    return;
                }
                x0(this.a.getContext(), this.G, this.P, this.T, f0(this.T, chatMessage, this.Q));
                return;
            }
            if (i == 1 && (obj instanceof Long) && (chatDialog = this.T) != null && chatDialog.id == ((Long) obj).longValue()) {
                this.T = this.a0.J(this.T.id);
                if (this.P != null) {
                    A0();
                }
            }
        }

        public void t0(qy1 qy1Var) {
            this.Y = qy1Var;
        }

        protected void v0(ChatMessage chatMessage, boolean z) {
            Resources resources = this.a.getResources();
            if (this.F == null || resources == null || chatMessage == null) {
                return;
            }
            boolean z2 = chatMessage.author == this.a0.D();
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.F.getLayoutParams();
            if (chatMessage.isError()) {
                q0(resources.getColor(t92.h), resources.getColor(t92.g), false, !z);
            } else if (chatMessage.isPending()) {
                q0(resources.getColor(t92.r), resources.getColor(t92.q), false, !z);
            } else if (z2) {
                q0(resources.getColor(t92.p), resources.getColor(t92.o), false, !z);
            } else {
                q0(resources.getColor(t92.j), resources.getColor(t92.i), !z, false);
            }
            layoutParams.gravity = z2 ? 5 : 3;
            this.F.setLayoutParams(layoutParams);
        }

        private void y0(List list) {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class g implements Linkify.TransformFilter {
        g() {
        }

        @Override // android.text.util.Linkify.TransformFilter
        public String transformUrl(Matcher matcher, String str) {
            return str;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static abstract class h extends RecyclerView.d0 {
        private final ChatTimeSpacer u;
        private final UUID v;

        public h(View view) {
            super(view);
            this.v = UUID.randomUUID();
            this.u = (ChatTimeSpacer) view.findViewById(ma2.H3);
        }

        public void P(Object obj, Object obj2, ChatDialog chatDialog) {
            if (obj instanceof ChatMessage) {
                if (obj2 instanceof ChatMessage) {
                    Q((ChatMessage) obj, (ChatMessage) obj2, chatDialog);
                    return;
                } else {
                    Q((ChatMessage) obj, null, chatDialog);
                    return;
                }
            }
            if (obj2 instanceof PushMessage) {
                R((PushMessage) obj, (PushMessage) obj2, chatDialog);
            } else {
                R((PushMessage) obj, null, chatDialog);
            }
        }

        public void S(Object obj, Object obj2, long j) {
            long j2;
            long j3;
            long j4;
            long j5;
            if (this.u == null) {
                return;
            }
            Calendar calendar = Calendar.getInstance();
            Calendar calendar2 = Calendar.getInstance();
            if (obj2 instanceof ChatMessage) {
                ChatMessage chatMessage = (ChatMessage) obj2;
                calendar.setTimeInMillis(chatMessage.time);
                j2 = chatMessage.author;
                j3 = chatMessage.id;
            } else if (obj2 instanceof PushMessage) {
                PushMessage pushMessage = (PushMessage) obj2;
                calendar.setTimeInMillis(pushMessage.getTime());
                j3 = pushMessage.getId();
                j2 = 0;
            } else {
                calendar.setTimeInMillis(System.currentTimeMillis());
                j2 = 0;
                j3 = 0;
            }
            if (obj instanceof ChatMessage) {
                ChatMessage chatMessage2 = (ChatMessage) obj;
                calendar2.setTimeInMillis(chatMessage2.time);
                j5 = chatMessage2.author;
                j4 = chatMessage2.id;
            } else if (obj instanceof PushMessage) {
                PushMessage pushMessage2 = (PushMessage) obj;
                calendar2.setTimeInMillis(pushMessage2.getTime());
                j4 = pushMessage2.getId();
                j5 = 0;
            } else {
                calendar2.setTimeInMillis(System.currentTimeMillis());
                j4 = 0;
                j5 = j2;
            }
            this.u.f(j4 <= j && j < j3 && j != 0);
            if (calendar.get(6) != calendar2.get(6) || obj == null) {
                this.u.c(calendar.getTimeInMillis());
            } else if (j2 != j5) {
                this.u.d();
            } else {
                this.u.e();
            }
        }

        protected void Q(ChatMessage chatMessage, ChatMessage chatMessage2, ChatDialog chatDialog) {
        }

        protected void R(PushMessage pushMessage, PushMessage pushMessage2, ChatDialog chatDialog) {
        }
    }
}
