package statemachine;

import java.io.PrintStream;

public final class ComputeInstanceContext
    extends FSMContext
{
//---------------------------------------------------------------
// Member methods.
//

    public ComputeInstanceContext(IComputeInstanceOwner owner)
    {
        super();

        _owner = owner;
        setState(ComputeInstanceFSM.PENDING);
        ComputeInstanceFSM.PENDING.Entry(this);
    }

    public synchronized void forceTerminate()
    {
        _transition = "forceTerminate";
        getState().forceTerminate(this);
        _transition = "";
        return;
    }

    public synchronized void provision()
    {
        _transition = "provision";
        getState().provision(this);
        _transition = "";
        return;
    }

    public synchronized void start()
    {
        _transition = "start";
        getState().start(this);
        _transition = "";
        return;
    }

    public synchronized void stop()
    {
        _transition = "stop";
        getState().stop(this);
        _transition = "";
        return;
    }

    public synchronized void terminate()
    {
        _transition = "terminate";
        getState().terminate(this);
        _transition = "";
        return;
    }

    public ComputeInstanceState getState()
        throws StateUndefinedException
    {
        if (_state == null)
        {
            throw(
                new StateUndefinedException());
        }

        return ((ComputeInstanceState) _state);
    }

    protected IComputeInstanceOwner getOwner()
    {
        return (_owner);
    }

//---------------------------------------------------------------
// Member data.
//

    transient private IComputeInstanceOwner _owner;

//---------------------------------------------------------------
// Inner classes.
//

    public static abstract class ComputeInstanceState
        extends State
    {
    //-----------------------------------------------------------
    // Member methods.
    //

        protected ComputeInstanceState(String name, int id)
        {
            super (name, id);
        }

        protected void Entry(ComputeInstanceContext context) {}
        protected void Exit(ComputeInstanceContext context) {}

        protected void forceTerminate(ComputeInstanceContext context)
        {
            Default(context);
        }

        protected void provision(ComputeInstanceContext context)
        {
            Default(context);
        }

        protected void start(ComputeInstanceContext context)
        {
            Default(context);
        }

        protected void stop(ComputeInstanceContext context)
        {
            Default(context);
        }

        protected void terminate(ComputeInstanceContext context)
        {
            Default(context);
        }

        protected void Default(ComputeInstanceContext context)
        {
            if (context.getDebugFlag() == true)
            {
                PrintStream str = 
                    context.getDebugStream();

                str.println(
                    "TRANSITION   : Default");
            }

            throw (
                new TransitionUndefinedException(
                    "State: " +
                    context.getState().getName() +
                    ", Transition: " +
                    context.getTransition()));
        }

    //-----------------------------------------------------------
    // Member data.
    //
    }

    /* package */ static abstract class ComputeInstanceFSM
    {
    //-----------------------------------------------------------
    // Member methods.
    //

    //-----------------------------------------------------------
    // Member data.
    //

        //-------------------------------------------------------
        // Statics.
        //
        public static ComputeInstanceFSM_Default.ComputeInstanceFSM_PENDING PENDING;
        public static ComputeInstanceFSM_Default.ComputeInstanceFSM_RUNNING RUNNING;
        public static ComputeInstanceFSM_Default.ComputeInstanceFSM_STOPPED STOPPED;
        public static ComputeInstanceFSM_Default.ComputeInstanceFSM_TERMINATED TERMINATED;
        private static ComputeInstanceFSM_Default Default;

        static
        {
            PENDING = new ComputeInstanceFSM_Default.ComputeInstanceFSM_PENDING("ComputeInstanceFSM.PENDING", 20);
            RUNNING = new ComputeInstanceFSM_Default.ComputeInstanceFSM_RUNNING("ComputeInstanceFSM.RUNNING", 21);
            STOPPED = new ComputeInstanceFSM_Default.ComputeInstanceFSM_STOPPED("ComputeInstanceFSM.STOPPED", 22);
            TERMINATED = new ComputeInstanceFSM_Default.ComputeInstanceFSM_TERMINATED("ComputeInstanceFSM.TERMINATED", 23);
            Default = new ComputeInstanceFSM_Default("ComputeInstanceFSM.Default", -1);
        }

    }

    protected static class ComputeInstanceFSM_Default
        extends ComputeInstanceState
    {
    //-----------------------------------------------------------
    // Member methods.
    //

        protected ComputeInstanceFSM_Default(String name, int id)
        {
            super (name, id);
        }

    //-----------------------------------------------------------
    // Inner classse.
    //


        private static final class ComputeInstanceFSM_PENDING
            extends ComputeInstanceFSM_Default
        {
        //-------------------------------------------------------
        // Member methods.
        //

            private ComputeInstanceFSM_PENDING(String name, int id)
            {
                super (name, id);
            }

            protected void provision(ComputeInstanceContext context)
            {

                if (context.getDebugFlag() == true)
                {
                    PrintStream str = context.getDebugStream();

                    str.println("TRANSITION   : ComputeInstanceFSM.PENDING.provision()");
                }

                if (context.getOwner().resourcesAvailable() && context.getOwner().networkAttached())
                {

                    (context.getState()).Exit(context);
                    // No actions.
                    context.setState(ComputeInstanceFSM.RUNNING);
                    (context.getState()).Entry(context);
                }
                else
                {
                    super.provision(context);
                }

                return;
            }

        //-------------------------------------------------------
        // Member data.
        //
        }

        private static final class ComputeInstanceFSM_RUNNING
            extends ComputeInstanceFSM_Default
        {
        //-------------------------------------------------------
        // Member methods.
        //

            private ComputeInstanceFSM_RUNNING(String name, int id)
            {
                super (name, id);
            }

            protected void forceTerminate(ComputeInstanceContext context)
            {

                if (context.getDebugFlag() == true)
                {
                    PrintStream str = context.getDebugStream();

                    str.println("TRANSITION   : ComputeInstanceFSM.RUNNING.forceTerminate()");
                }


                (context.getState()).Exit(context);
                context.setState(ComputeInstanceFSM.TERMINATED);
                (context.getState()).Entry(context);
                return;
            }

            protected void stop(ComputeInstanceContext context)
            {

                if (context.getDebugFlag() == true)
                {
                    PrintStream str = context.getDebugStream();

                    str.println("TRANSITION   : ComputeInstanceFSM.RUNNING.stop()");
                }


                (context.getState()).Exit(context);
                context.setState(ComputeInstanceFSM.STOPPED);
                (context.getState()).Entry(context);
                return;
            }

        //-------------------------------------------------------
        // Member data.
        //
        }

        private static final class ComputeInstanceFSM_STOPPED
            extends ComputeInstanceFSM_Default
        {
        //-------------------------------------------------------
        // Member methods.
        //

            private ComputeInstanceFSM_STOPPED(String name, int id)
            {
                super (name, id);
            }

            protected void start(ComputeInstanceContext context)
            {

                if (context.getDebugFlag() == true)
                {
                    PrintStream str = context.getDebugStream();

                    str.println("TRANSITION   : ComputeInstanceFSM.STOPPED.start()");
                }


                (context.getState()).Exit(context);
                context.setState(ComputeInstanceFSM.RUNNING);
                (context.getState()).Entry(context);
                return;
            }

            protected void terminate(ComputeInstanceContext context)
            {

                if (context.getDebugFlag() == true)
                {
                    PrintStream str = context.getDebugStream();

                    str.println("TRANSITION   : ComputeInstanceFSM.STOPPED.terminate()");
                }

                if (context.getOwner().noActiveVolumes())
                {

                    (context.getState()).Exit(context);
                    // No actions.
                    context.setState(ComputeInstanceFSM.TERMINATED);
                    (context.getState()).Entry(context);
                }
                else
                {
                    super.terminate(context);
                }

                return;
            }

        //-------------------------------------------------------
        // Member data.
        //
        }

        private static final class ComputeInstanceFSM_TERMINATED
            extends ComputeInstanceFSM_Default
        {
        //-------------------------------------------------------
        // Member methods.
        //

            private ComputeInstanceFSM_TERMINATED(String name, int id)
            {
                super (name, id);
            }

        //-------------------------------------------------------
        // Member data.
        //
        }

    //-----------------------------------------------------------
    // Member data.
    //
    }
}
