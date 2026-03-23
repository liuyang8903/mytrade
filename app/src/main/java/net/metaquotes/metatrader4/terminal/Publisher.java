package net.metaquotes.metatrader4.terminal;

import android.os.Handler;
import android.os.Message;
import defpackage.sy1;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.metaquotes.common.tools.Keep;
import net.metaquotes.metatrader4.tools.ExceptionHandler;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
@Keep
/* loaded from: classes.dex */
public class Publisher {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static volatile Handler _sHandler;
    private static Message _sLast;
    private static final Map<Integer, List<WeakReference<sy1>>> _sHandlers = new HashMap();
    private static final Object _sLock = new Object();

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static class a {
        private long a;
        private Object b;

        public a(long j, Object obj) {
            this.a = j;
            this.b = obj;
        }

        public long a() {
            return this.a;
        }

        public Object b() {
            return this.b;
        }
    }

    public static synchronized void clearLast(Message message) {
        synchronized (Publisher.class) {
            if (_sLast == message) {
                _sLast = null;
            }
        }
    }

    public static boolean hasHandler(int i, sy1 sy1Var) {
        synchronized (_sLock) {
            try {
                List<WeakReference<sy1>> list = _sHandlers.get(Integer.valueOf(i));
                if (list != null && !list.isEmpty()) {
                    for (int size = list.size() - 1; size >= 0; size--) {
                        WeakReference<sy1> weakReference = list.get(size);
                        if (weakReference != null && weakReference.get() == sy1Var) {
                            return true;
                        }
                    }
                    return false;
                }
                return false;
            } finally {
            }
        }
    }

    public static void notifyHandlers(int i, int i2, int i3, Object obj) {
        List<WeakReference<sy1>> list;
        sy1 sy1Var;
        synchronized (_sLock) {
            list = _sHandlers.get(Integer.valueOf(i));
        }
        if (list == null) {
            return;
        }
        for (int i4 = 0; i4 < list.size(); i4++) {
            WeakReference<sy1> weakReference = list.get(i4);
            if (weakReference != null && (sy1Var = weakReference.get()) != null) {
                try {
                    sy1Var.a(i2, i3, obj);
                } catch (Exception e) {
                    ExceptionHandler.c(Thread.currentThread(), e);
                }
            }
        }
    }

    public static void publish(int i, int i2, int i3, Object obj) {
        pumpMessage(i, i2, i3, obj);
    }

    @Keep
    public static boolean pumpMessage(int i, int i2, int i3, Object obj) {
        if (_sHandler != null) {
            return sendMessage(i, i2, i3, obj);
        }
        return false;
    }

    private static synchronized boolean sendMessage(int i, int i2, int i3, Object obj) {
        synchronized (Publisher.class) {
            Message message = _sLast;
            if (message != null && message.what == i && message.arg1 == i2 && message.arg2 == i3 && message.obj == obj) {
                return false;
            }
            Message obtain = Message.obtain(_sHandler, i, i2, i3, obj);
            if (!_sHandler.sendMessage(obtain)) {
                return false;
            }
            _sLast = obtain;
            return true;
        }
    }

    public static void setHandler(Handler handler) {
        _sHandler = handler;
    }

    public static void subscribe(int i, sy1 sy1Var) {
        List<WeakReference<sy1>> list;
        if (sy1Var == null) {
            return;
        }
        synchronized (_sLock) {
            try {
                Map<Integer, List<WeakReference<sy1>>> map = _sHandlers;
                if (map.containsKey(Integer.valueOf(i))) {
                    list = map.get(Integer.valueOf(i));
                } else {
                    ArrayList arrayList = new ArrayList();
                    map.put(Integer.valueOf(i), arrayList);
                    list = arrayList;
                }
                if (list != null) {
                    list.add(new WeakReference<>(sy1Var));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void unsubscribe(int i, sy1 sy1Var) {
        synchronized (_sLock) {
            try {
                List<WeakReference<sy1>> list = _sHandlers.get(Integer.valueOf(i));
                if (list == null) {
                    return;
                }
                int size = list.size() - 1;
                while (true) {
                    if (size < 0) {
                        break;
                    }
                    WeakReference<sy1> weakReference = list.get(size);
                    if (weakReference != null) {
                        sy1 sy1Var2 = weakReference.get();
                        if (sy1Var2 == null) {
                            list.remove(size);
                        } else if (sy1Var2 == sy1Var) {
                            list.remove(size);
                            break;
                        }
                    }
                    size--;
                }
                if (list.size() == 0) {
                    _sHandlers.remove(Integer.valueOf(i));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void publish(int i, int i2, int i3) {
        pumpMessage(i, i2, i3, null);
    }

    public static void publish(int i) {
        pumpMessage(i, 0, 0, null);
    }
}
