package org.example.idGenerator;

import org.hibernate.annotations.Parameter;
import org.hibernate.boot.model.naming.Identifier;
import org.hibernate.boot.model.relational.Database;
import org.hibernate.boot.model.relational.Sequence;
import org.hibernate.engine.jdbc.env.spi.IdentifierHelper;
import org.hibernate.engine.spi.SharedSessionContractImplementor;
import org.hibernate.generator.*;
import org.hibernate.id.IdentifierGenerator;
import org.hibernate.id.enhanced.SequenceStyleGenerator;
import org.hibernate.mapping.Column;
import org.hibernate.mapping.PrimaryKey;
import org.hibernate.mapping.Table;

import java.lang.reflect.Member;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.EnumSet;
import java.util.Properties;

public class MySequenceGenerator implements IdentifierGenerator {

    public static  int generationCount = 0;
    private  final Identifier sequenceName;
    private final String sqlSelectFrag;
    public MySequenceGenerator(MySequenceGenerated config, Member member, GeneratorCreationContext context){
        System.out.println("Calling MySequenceGenerator constructor: ");

        final  String name = config.name();

        final Database database = context.getDatabase();
        final IdentifierHelper identifierHelper = database.getJdbcEnvironment().getIdentifierHelper();
        Sequence sequence = database.getDefaultNamespace().createSequence(
               identifierHelper.toIdentifier(name),
                (physicalName)-> new Sequence(
                        null,
                        database.getDefaultNamespace().getPhysicalName().catalog(),
                        database.getDefaultNamespace().getPhysicalName().schema(),
                        physicalName,
                        config.initialValue(),
                        config.increment_size()
                )
        );


        this.sequenceName = sequence.getName().getSequenceName();
        this.sqlSelectFrag = database
                .getDialect()
                .getSequenceSupport()
                .getSequenceNextValString(sequenceName.render(database.getDialect()));
    }

    @Override
    public Object generate(SharedSessionContractImplementor sharedSessionContractImplementor, Object o) {
        generationCount++;
        try {
            final PreparedStatement st = sharedSessionContractImplementor.getJdbcCoordinator()
                    .getStatementPreparer().prepareStatement(sqlSelectFrag);
                try {
                    final ResultSet rs = sharedSessionContractImplementor.getJdbcCoordinator()
                            .getResultSetReturn().extract(st, sqlSelectFrag);
                    try {
                        rs.next();
                        return rs.getLong(1);
                    }finally {
                        try {
                            sharedSessionContractImplementor.getJdbcCoordinator().getLogicalConnection()
                                    .getResourceRegistry().release(rs, st);
                        }catch (Throwable ignore){

                        }
                    }
                }finally {
                    sharedSessionContractImplementor.getJdbcCoordinator()
                            .getLogicalConnection().getResourceRegistry().release(st);
                    sharedSessionContractImplementor.getJdbcCoordinator().afterStatementExecution();
                }
        }catch (SQLException sqle){
            throw sharedSessionContractImplementor.getJdbcServices()
                    .getSqlExceptionHelper().convert(
                            sqle,
                            "could not get next sequence value",
                            sqlSelectFrag
                    );
        }
    }

    @Override
    public EnumSet<EventType> getEventTypes() {
        return EventTypeSets.INSERT_ONLY;
    }
}
