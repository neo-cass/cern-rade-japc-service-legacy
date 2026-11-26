package cern.japc.japc2lv.apvobtainer;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.concurrent.ConcurrentLinkedQueue;

import javax.security.auth.login.LoginException;

import org.junit.jupiter.api.Test;

import cern.japc.core.AcquiredParameterValue;
import cern.japc.core.ParameterException;
import cern.japc.value.Type;
import cern.rbac.RbacService;
import cern.rbac.RbacUser;
import cern.rbac.RbacUserManager;
import cern.rbac.Token;

/**
 * @author atarasen
 *
 */

public class ApvObtainerTest 
{

	ApvObtainer apvObtainer = new ApvObtainer();
	/**
	 * Test method for {@link cern.japc.japc2lv.apvobtainer.ApvObtainer#getJAPCParameter(java.lang.String)}.
	 */
//	@Test
//	public void testGetJAPCParameterDescriptor() 
//	{
//	    
//
//	        System.setProperty("japc.dirservice.desc.provider.enabled", "true");
//
//
//		try
//		{
//			//Map
//			//Commented until the problem with Random-abcopm01/RandomP not resolved
//			/*JapcParameterDescriptor parameterDescriptor = apvObtainer.getParameterDescriptor("Random-abcopm01/RandomP");
//			assertEquals(parameterDescriptor.type, Type.MAP);
//			assertTrue(parameterDescriptor.getFieldDataTypes()!=null);
//			assertTrue(parameterDescriptor.getFieldDataTypes().length > 0);
//			assertTrue(parameterDescriptor.getFieldNames()!=null);
//			assertTrue(parameterDescriptor.getFieldNames().length > 0);
//			assertEquals(parameterDescriptor.getFieldNames().length, parameterDescriptor.getFieldDataTypes().length);*/
//
//			//Simple
//			JapcParameterDescriptor parameterDescriptor = apvObtainer.getParameterDescriptor("AllDataTypes/SCALARS#DOUBLE");
////			
////			
////			
//			
//			assertEquals(parameterDescriptor.getType(), Type.SIMPLE);
//			assertTrue(parameterDescriptor.getFieldDataTypes()!=null);
//			assertTrue(parameterDescriptor.getFieldDataTypes().length == 1);
//			assertTrue(parameterDescriptor.getFieldNames()!=null);
//			assertTrue(parameterDescriptor.getFieldNames().length == 1);
//
//		} 
//		catch (ParameterException e) 
//		{
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//
//	}
	
	/**
	 * Test a normal get operation
	 */
@Test
public void testGetJParameter()
{
	    try
	    {
            AcquiredParameterValue apv = apvObtainer.getJparameter("RADE_secure_test_2/Unprot#value", "ALL");
            assertEquals(apv.getParameterName(), "RADE_secure_test_2/Unprot#value");
            assertEquals(Type.SIMPLE,apv.getValue().getType());

            assertTrue(apv.getValue()!= null);
            
        } 
	    catch (ParameterException e) 
	    {
            e.printStackTrace();
        }
	}
	
   /**
    *  Test a secure get operation
    */
//   @Test
//   //TODO improve the test and also for location
//   public void testGetJParameterSecure()
//   {
//       try
//       {
//           
//            ConcurrentLinkedQueue<RbacUser> rbacUserList =  RbacService.getRbacUserList();
//
//            Token token;
//            token = new Token("prueba", "rbaguest", "Secur1ty");
//            token.login();
//
//            RbacUserManager.addTokenToRbacUserList(token, rbacUserList);
//                        
//            AcquiredParameterValue apv = apvObtainer.getJparameter("RADE_secure_test_2/Unprot#value", "ALL", "fmarazit", "Secur1ty", token.getRbaToken().getSerialId());
//            assertEquals(apv.getParameterName(), "RADE_secure_test_2/Unprot#value");
//            assertEquals(Type.SIMPLE,apv.getValue().getType());
//
//            assertTrue(apv.getValue()!= null);
//       } 
//       catch (LoginException e) 
//       {
//            e.printStackTrace();           
//       } 
//       catch (ParameterException e) 
//       {
//           e.printStackTrace();
//       }
//   }
	

}
